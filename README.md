# Papelaria

API didática de controle de estoque de uma papelaria, no padrão do curso [suporteos2026](https://github.com/jeffersonarpasserini/suporteos2026), com paridade das aulas **08–17** (CRUD/paginação, OpenAPI, pessoas/vendas, concorrência, JWT, autorização, JaCoCo, refresh e auditoria).

## Domínio

- Categoria ← `GrupoProduto` do projeto de referência
- Produto, Fornecedor, Pessoa, Cliente, Colaborador, Venda
- Conta de acesso, JWT, refresh token e auditoria de segurança

Consulte o [tema do projeto](docs/tema-do-projeto.md).

## Correspondência

| Referência | Papelaria |
|---|---|
| `GrupoProduto` | `Categoria` |
| `Produto` | `Produto` |
| `Fornecedor` | `Fornecedor` |

## Executando no IntelliJ

1. JDK **21** no Project SDK.
2. Abra `/home/pedro/Desktop/Estudos/papelaria2026` (Maven).
3. Garanta o `.env` na raiz (já preparado neste notebook; senhas só no `.env`, não versionado).
4. Postgres Docker (porta **5433**, para não conflitar com o cybhorrisk na 5432):

```bash
docker compose up -d
```

5. Run → **Papelaria (dev)** → ▶  
   Active profiles = `dev`, main class `PapelariaApplication`.

### Conferir

- Health: http://localhost:8080/api/health → `OK`  
  (pare o cybhorrisk se a 8080 estiver ocupada)
- Swagger: http://localhost:8080/swagger-ui.html
- Login admin (já provisionado): use `INITIAL_ADMIN_LOGIN` / `INITIAL_ADMIN_PASSWORD` do `.env`

## pgAdmin

Servidor **Papelaria 2026 (Docker)** → `localhost:5433`, user `papelaria_app`, maintenance DB `papelaria_dev`.  
Senha = `DB_DEV_PASSWORD` do `.env`. Reinicie o pgAdmin se o servidor não aparecer.

Bancos: `papelaria_dev`, `papelaria_test`, `papelaria_diff`, `papelaria_reference`.

## API (visão geral)

- `/api/categorias`, `/api/produtos`, `/api/fornecedores`
- `/api/pessoas`, `/api/clientes`, `/api/colaboradores`, `/api/vendas`
- `/api/autenticacao`, `/api/contas-acesso`, `/api/auditoria-seguranca`

Rotas de negócio exigem `Authorization: Bearer <token>` (exceto health, OpenAPI e login/refresh/logout).

## Testes

```bash
./mvnw test
./mvnw clean verify
```

## Marcos (tags)

```text
aula-08-crud-paginacao
aula-09-openapi
aula-10-vendas
aula-11-concorrencia
aula-12-autenticacao-http-basic
aula-13-jwt
aula-14-autorizacao
aula-15-testes-cobertura
aula-16-refresh-token
aula-17-auditoria-seguranca
```
