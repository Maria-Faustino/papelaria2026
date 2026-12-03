# Graph Report - papelaria2026  (2026-12-03)

## Corpus Check
- 150 files · ~28,282 words
- Verdict: corpus is large enough that graph structure adds value.
- Unclassified: 12 file(s) not represented in the graph (top: .properties 6, (none) 3, .example 1)

## Summary
- 1141 nodes · 3965 edges · 48 communities (25 shown, 23 thin omitted)
- Extraction: 86% EXTRACTED · 14% INFERRED · 0% AMBIGUOUS · INFERRED: 551 edges (avg confidence: 0.85)
- Token cost: 0 input · 0 output

## Graph Freshness
- Built from commit: `85265612`
- Run `git rev-parse HEAD` and compare to check if the graph is stale.
- Run `graphify update .` after code changes (no API cost).

## Community Hubs (Navigation)
- io.swagger.v3.oas.annotations.Operation
- Fornecedor
- ContaAcessoSecurityTest.java
- Produto
- ProdutoTest
- Tema do projeto Papelaria
- ApiExceptionHandler.java
- Venda
- ContaAcesso
- com.maria:papelaria
- SessaoAutenticacaoService.java
- Pessoa
- io.swagger.v3.oas.annotations.media.Schema
- SessaoRefreshToken
- DocumentoFiscal
- ProdutoRepository
- org.junit.jupiter.api.Test
- org.springframework.data.domain.Pageable
- TipoEventoSeguranca
- Colaborador
- ProdutoController.java
- SessaoAutenticacaoService
- Categoria
- AutenticacaoController.java
- ProtecaoAutenticacao
- Status
- VendaServiceTest.java
- ContaAcessoController.java
- CategoriaService
- Cliente
- ProdutoService
- org.springframework.data.jpa.repository.Query
- ProtecaoAutenticacaoApiTest
- .cadastrar
- .cadastrar
- AuditoriaSegurancaService
- CicloTokenApiTest
- org.springframework.stereotype.Component
- .getId
- .adicionarProduto
- PersistenciaJpaTest
- pgAdmin — Papelaria
- DocumentoFiscalApiTest

## God Nodes (most connected - your core abstractions)
1. `Produto` - 77 edges
2. `ContaAcesso` - 55 edges
3. `Pessoa` - 55 edges
4. `Status` - 52 edges
5. `Categoria` - 49 edges
6. `Venda` - 41 edges
7. `Colaborador` - 33 edges
8. `ApiError` - 32 edges
9. `Fornecedor` - 32 edges
10. `SessaoRefreshToken` - 32 edges

## Surprising Connections (you probably didn't know these)
- `Executando no IntelliJ` --references--> `PapelariaApplication`  [INFERRED]
  README.md → src/main/java/com/maria/papelaria/PapelariaApplication.java
- `AuditoriaSegurancaController` --references--> `AuditoriaSegurancaService`  [EXTRACTED]
  src/main/java/com/maria/papelaria/api/controller/AuditoriaSegurancaController.java → src/main/java/com/maria/papelaria/application/AuditoriaSegurancaService.java
- `AutenticacaoController` --references--> `AutenticacaoService`  [EXTRACTED]
  src/main/java/com/maria/papelaria/api/controller/AutenticacaoController.java → src/main/java/com/maria/papelaria/application/AutenticacaoService.java
- `CategoriaController` --references--> `CategoriaMapper`  [EXTRACTED]
  src/main/java/com/maria/papelaria/api/controller/CategoriaController.java → src/main/java/com/maria/papelaria/api/mapper/CategoriaMapper.java
- `CategoriaController` --references--> `CategoriaService`  [EXTRACTED]
  src/main/java/com/maria/papelaria/api/controller/CategoriaController.java → src/main/java/com/maria/papelaria/application/CategoriaService.java

## Import Cycles
- None detected.

## Communities (48 total, 23 thin omitted)

### Community 0 - "io.swagger.v3.oas.annotations.Operation"
Cohesion: 0.28
Nodes (5): CategoriaController, ProdutoController, CategoriaResponse, ProdutoResponse, ApiError

### Community 1 - "Fornecedor"
Cohesion: 0.14
Nodes (4): FornecedorService, Fornecedor, FornecedorRepository, FornecedorTest

### Community 2 - "ContaAcessoSecurityTest.java"
Cohesion: 0.19
Nodes (3): OpenApiDocumentationTest, AdministradorInicialServiceTest, PapelariaApplicationTests

### Community 5 - "Tema do projeto Papelaria"
Cohesion: 0.09
Nodes (18): Correspondência com o projeto de referência, Entidade de classificação, Entidade principal, Entidade relacionada, Exemplos, Identificação, Relacionamento, Tema do projeto Papelaria (+10 more)

### Community 6 - "ApiExceptionHandler.java"
Cohesion: 0.11
Nodes (6): ApiExceptionHandler, CredenciaisInvalidasException, RecursoDuplicadoException, RecursoEmUsoException, RecursoNaoEncontradoException, RefreshTokenInvalidoException

### Community 9 - "Venda"
Cohesion: 0.06
Nodes (16): VendaController, ItemVendaResponse, VendaResponse, VendaResumoResponse, VendaMapper, VendaService, ItemVenda, StatusVenda (+8 more)

### Community 10 - "ContaAcesso"
Cohesion: 0.06
Nodes (15): StatusContaAcessoRequest, AdministradorInicialService, ContaAcessoService, AdministradorInicialProperties, AdministradorInicialRunner, ContaAcesso, PerfilAcesso, ADMINISTRADOR (+7 more)

### Community 13 - "SessaoAutenticacaoService.java"
Cohesion: 0.05
Nodes (7): TokenService, JwtConfig, JwtProperties, OpenApiConfig, ProtecaoAutenticacaoProperties, RefreshTokenProperties, SecurityConfig

### Community 14 - "Pessoa"
Cohesion: 0.08
Nodes (7): ClienteController, ClienteAtualizacaoRequest, ClienteRequest, ClienteResponse, ClienteMapper, PessoaService, Pessoa

### Community 15 - "io.swagger.v3.oas.annotations.media.Schema"
Cohesion: 0.10
Nodes (6): CategoriaAtualizacaoRequest, CategoriaRequest, ItemVendaRequest, MovimentacaoEstoqueRequest, ProdutoAtualizacaoRequest, VendaRequest

### Community 16 - "SessaoRefreshToken"
Cohesion: 0.10
Nodes (9): MotivoRevogacaoRefreshToken, CONTA_INATIVA, EXPIRACAO_ABSOLUTA, INATIVIDADE, LOGOUT, LOGOUT_GLOBAL, REUTILIZACAO, SessaoRefreshToken (+1 more)

### Community 17 - "DocumentoFiscal"
Cohesion: 0.13
Nodes (6): CnpjValidator, CnpjValido, CpfValidator, CpfValido, DocumentoFiscal, DocumentoFiscalTest

### Community 18 - "ProdutoRepository"
Cohesion: 0.16
Nodes (4): CategoriaRepository, ProdutoRepository, VendaRepository, CategoriaServiceUnitTest

### Community 21 - "TipoEventoSeguranca"
Cohesion: 0.11
Nodes (15): EventoSegurancaResponse, EventoSeguranca, TipoEventoSeguranca, BLOQUEIO_TEMPORARIO_ATIVADO, CONTA_CRIADA, LOGIN_FALHA, LOGIN_RECUSADO_BLOQUEIO, LOGIN_SUCESSO (+7 more)

### Community 22 - "Colaborador"
Cohesion: 0.14
Nodes (10): ColaboradorAtualizacaoRequest, ColaboradorService, Colaborador, FuncaoColaborador, ADMINISTRATIVO, ESTOQUISTA, GERENTE, VENDEDOR (+2 more)

### Community 25 - "SessaoAutenticacaoService"
Cohesion: 0.14
Nodes (4): AutenticacaoService, SessaoAutenticacaoService, TokenAcesso, TokensAutenticacao

### Community 27 - "AutenticacaoController.java"
Cohesion: 0.23
Nodes (6): AuditoriaSegurancaController, AutenticacaoController, LoginRequest, RefreshTokenRequest, TokenResponse, HealthController

### Community 29 - "Status"
Cohesion: 0.16
Nodes (7): ColaboradorController, ColaboradorRequest, ColaboradorResponse, ColaboradorMapper, Status, ATIVO, INATIVO

### Community 32 - "ContaAcessoController.java"
Cohesion: 0.29
Nodes (6): ContaAcessoController, AlterarSenhaContaRequest, ContaAcessoRequest, ContaAcessoResponse, PerfisContaAcessoRequest, ContaAcessoMapper

### Community 34 - "Cliente"
Cohesion: 0.24
Nodes (3): ClienteService, Cliente, ClienteRepository

### Community 38 - ".cadastrar"
Cohesion: 0.23
Nodes (4): PessoaController, PessoaRequest, PessoaResponse, PessoaMapper

### Community 39 - ".cadastrar"
Cohesion: 0.26
Nodes (4): FornecedorController, FornecedorRequest, FornecedorResponse, FornecedorMapper

### Community 40 - "AuditoriaSegurancaService"
Cohesion: 0.30
Nodes (3): AuditoriaSegurancaService, ProtecaoAutenticacaoService, ProtecaoAutenticacaoRepository

### Community 42 - "org.springframework.stereotype.Component"
Cohesion: 0.31
Nodes (3): ProdutoRequest, CategoriaMapper, ProdutoMapper

### Community 46 - "pgAdmin — Papelaria"
Cohesion: 0.40
Nodes (4): Erros comuns, pgAdmin — Papelaria, Sem Docker, Servidor Docker (recomendado neste notebook)

## Knowledge Gaps
- **32 isolated node(s):** `com.maria:papelaria`, `VENDEDOR`, `ESTOQUISTA`, `GERENTE`, `ADMINISTRATIVO` (+27 more)
  These have ≤1 connection - possible missing edges or undocumented components. (Counts symbols only; 151 node(s) total have ≤1 connection when file, concept and rationale nodes are included.)
- **23 thin communities (<3 nodes) omitted from report** — run `graphify query` to explore isolated nodes.

## Suggested Questions
_Questions this graph is uniquely positioned to answer:_

- **Why does `Pessoa` connect `Pessoa` to `Cliente`, `ContaAcessoSecurityTest.java`, `ProtecaoAutenticacaoApiTest`, `.cadastrar`, `Produto.java`, `Venda`, `ContaAcesso`, `CicloTokenApiTest`, `ProdutoRepository`, `org.junit.jupiter.api.Test`, `org.springframework.data.domain.Pageable`, `Colaborador`, `ProdutoController.java`, `Status`, `org.springframework.transaction.annotation.Transactional`?**
  _High betweenness centrality (0.089) - this node is a cross-community bridge._
- **What connects `com.maria:papelaria`, `VENDEDOR`, `ESTOQUISTA` to the rest of the system?**
  _32 weakly-connected nodes found - possible documentation gaps or missing edges._
- **Should `Fornecedor` be split into smaller, more focused modules?**
  _Cohesion score 0.14492753623188406 - nodes in this community are weakly interconnected._
- **Why does `Produto` connect `Produto` to `Fornecedor`, `ContaAcessoSecurityTest.java`, `ProdutoService`, `ProdutoTest`, `Produto.java`, `Venda`, `org.springframework.stereotype.Component`, `.getId`, `.adicionarProduto`, `ProdutoRepository`, `org.springframework.data.domain.Pageable`, `ProdutoController.java`, `localdate`, `Categoria`, `Status`, `org.springframework.transaction.annotation.Transactional`?**
  _High betweenness centrality (0.087) - this node is a cross-community bridge._
- **Should `Tema do projeto Papelaria` be split into smaller, more focused modules?**
  _Cohesion score 0.08695652173913043 - nodes in this community are weakly interconnected._
- **Why does `Status` connect `Status` to `io.swagger.v3.oas.annotations.Operation`, `CategoriaService`, `Cliente`, `Fornecedor`, `ProdutoTest`, `Produto`, `.cadastrar`, `.cadastrar`, `ContaAcessoSecurityTest.java`, `ContaAcesso`, `Pessoa`, `io.swagger.v3.oas.annotations.media.Schema`, `ProdutoRepository`, `org.springframework.data.domain.Pageable`, `ProdutoController.java`, `localdate`, `Categoria`, `org.springframework.transaction.annotation.Transactional`?**
  _High betweenness centrality (0.064) - this node is a cross-community bridge._
- **Should `ApiExceptionHandler.java` be split into smaller, more focused modules?**
  _Cohesion score 0.11363636363636363 - nodes in this community are weakly interconnected._