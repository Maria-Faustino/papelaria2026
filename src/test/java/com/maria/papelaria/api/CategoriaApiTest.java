package com.maria.papelaria.api;

import com.maria.papelaria.domain.Categoria;
import com.maria.papelaria.domain.Produto;
import com.maria.papelaria.repository.CategoriaRepository;
import com.maria.papelaria.repository.ProdutoRepository;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@SpringBootTest
@AutoConfigureMockMvc(addFilters = false)
@ActiveProfiles("test")
@Transactional
class CategoriaApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CategoriaRepository repository;

    @Autowired
    private ProdutoRepository produtoRepository;

    @Test
    void deveAlterarEInativarGrupo() throws Exception {
        Categoria categoria = repository.save(new Categoria("Grupo original"));

        mockMvc.perform(put("/api/categorias/{id}", categoria.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"nome\":\"Grupo alterado\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.nome").value("Grupo alterado"));

        mockMvc.perform(put("/api/categorias/{id}/status", categoria.getId())
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"status\":\"INATIVO\"}"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.status").value("INATIVO"));
    }

    @Test
    void deveBuscarGrupoPorIdParaPreencherTelaDeAlteracao() throws Exception {
        Categoria categoria = repository.save(new Categoria("Grupo para alteração"));

        mockMvc.perform(get("/api/categorias/{id}", categoria.getId()))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value(categoria.getId()))
                .andExpect(jsonPath("$.nome").value("Grupo para alteração"))
                .andExpect(jsonPath("$.status").value("ATIVO"));
    }

    @Test
    void devePesquisarGruposComPaginacao() throws Exception {
        repository.save(new Categoria("Material escolar"));
        repository.save(new Categoria("Equipamentos"));

        mockMvc.perform(get("/api/categorias")
                        .param("nome", "material")
                        .param("page", "0")
                        .param("size", "5"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.conteudo.length()").value(1))
                .andExpect(jsonPath("$.conteudo[0].nome").value("Material escolar"))
                .andExpect(jsonPath("$.pagina").value(0))
                .andExpect(jsonPath("$.tamanho").value(5));
    }

    @Test
    void deveExcluirGrupoSemProdutos() throws Exception {
        Categoria categoria = repository.save(new Categoria("Grupo descartável"));

        mockMvc.perform(delete("/api/categorias/{id}", categoria.getId()))
                .andExpect(status().isNoContent());
    }

    @Test
    void naoDeveExcluirGrupoQuePossuiProdutos() throws Exception {
        Categoria categoria = repository.save(new Categoria("Grupo em uso"));
        Produto produto = new Produto(
                "GRUPO-EM-USO-001",
                "Produto relacionado",
                BigDecimal.ONE,
                BigDecimal.TEN,
                LocalDate.of(2026, 9, 29));
        categoria.adicionarProduto(produto);
        produtoRepository.saveAndFlush(produto);

        mockMvc.perform(delete("/api/categorias/{id}", categoria.getId()))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.message").value(
                        "Grupo de produto não pode ser excluído porque possui produtos"));
    }
}
