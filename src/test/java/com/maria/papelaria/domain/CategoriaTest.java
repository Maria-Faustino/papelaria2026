package com.maria.papelaria.domain;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertSame;
import static org.junit.jupiter.api.Assertions.assertThrows;

class CategoriaTest {

    @Test
    void deveAdicionarProdutoEManejarOsDoisLadosDaAssociacao() {
        Categoria categoria = new Categoria("Papelaria");
        Produto produto = novoProduto("7890000000001");

        categoria.adicionarProduto(produto);

        assertEquals(1, categoria.getProdutos().size());
        assertSame(produto, categoria.getProdutos().getFirst());
        assertSame(categoria, produto.getCategoria());
    }

    @Test
    void naoDeveAdicionarProdutoNulo() {
        Categoria categoria = new Categoria("Papelaria");

        assertThrows(NullPointerException.class, () -> categoria.adicionarProduto(null));
    }

    @Test
    void naoDeveAdicionarDoisProdutosComOMesmoCodigo() {
        Categoria categoria = new Categoria("Papelaria");
        categoria.adicionarProduto(novoProduto("7890000000001"));

        IllegalArgumentException excecao = assertThrows(
                IllegalArgumentException.class,
                () -> categoria.adicionarProduto(novoProduto("7890000000001")));

        assertEquals("Código de barras já utilizado no grupo", excecao.getMessage());
    }

    @Test
    void naoDevePermitirQueProdutoPertençaADoisGrupos() {
        Categoria papelaria = new Categoria("Papelaria");
        Categoria materialEscolar = new Categoria("Material escolar");
        Produto produto = novoProduto("7890000000001");
        papelaria.adicionarProduto(produto);

        IllegalStateException excecao = assertThrows(
                IllegalStateException.class,
                () -> materialEscolar.adicionarProduto(produto));

        assertEquals("Produto já pertence a outra categoria", excecao.getMessage());
    }

    @Test
    void naoDeveExporUmaListaInternaModificavel() {
        Categoria categoria = new Categoria("Papelaria");
        Produto produto = novoProduto("7890000000001");
        categoria.adicionarProduto(produto);

        assertThrows(
                UnsupportedOperationException.class,
                () -> categoria.getProdutos().add(novoProduto("7890000000002")));
    }

    @Test
    void deveAlterarNomeRemovendoEspacosExternos() {
        Categoria categoria = new Categoria("Papelaria");

        categoria.alterarNome("  Material escolar  ");

        assertEquals("Material escolar", categoria.getNome());
    }

    private Produto novoProduto(String codigoBarras) {
        return new Produto(
                codigoBarras,
                "Caderno",
                new BigDecimal("3.000"),
                new BigDecimal("12.90"),
                LocalDate.of(2026, 8, 20));
    }
}
