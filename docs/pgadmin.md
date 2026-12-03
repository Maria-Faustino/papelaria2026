# pgAdmin — Papelaria

## Servidor Docker (recomendado neste notebook)

O `docker compose up -d` sobe o Postgres na porta **5433** (evita conflito com outros projetos na 5432).

No pgAdmin use o servidor **Papelaria 2026 (Docker)** (já cadastrado) ou cadastre:

| Campo | Valor |
|---|---|
| Host | `localhost` |
| Port | `5433` |
| Maintenance database | `papelaria_dev` |
| Username | `papelaria_app` |
| Password | valor de `DB_DEV_PASSWORD` no `.env` |

Bancos: `papelaria_dev`, `papelaria_test`, `papelaria_diff`, `papelaria_reference`.

## Sem Docker

Crie o role e os bancos no Query Tool do `postgres`, usando a **mesma** senha que estiver no `.env` (`DB_DEV_PASSWORD`). Não versionar a senha neste documento.

```sql
CREATE ROLE papelaria_app WITH LOGIN PASSWORD '…mesma do .env…';
CREATE DATABASE papelaria_dev OWNER papelaria_app;
CREATE DATABASE papelaria_test OWNER papelaria_app;
CREATE DATABASE papelaria_diff OWNER papelaria_app;
CREATE DATABASE papelaria_reference OWNER papelaria_app;
```

## Erros comuns

| Sintoma | Causa provável | Ação |
|---|---|---|
| `password authentication failed` | senha do `.env` ≠ role | alinhar `.env` e o role |
| `connection refused` na 5433 | container parado | `docker compose up -d` |
| porta 5432 em uso por outro projeto | conflito | este projeto usa **5433** |
