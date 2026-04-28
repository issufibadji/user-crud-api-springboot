# API Reference

Base URL: `http://localhost:8081`

Todos os endpoints consomem e produzem `application/json`.

---

## POST /usuario

Cadastra um novo usuário.

### Request

**Body** (JSON):

```json
{
  "nome": "João Silva",
  "email": "joao@email.com"
}
```

| Campo | Tipo | Obrigatório | Descrição |
|---|---|---|---|
| `nome` | string | sim | Nome do usuário |
| `email` | string | sim | E-mail único do usuário |

### Response

| Status | Descrição |
|---|---|
| `200 OK` | Usuário cadastrado com sucesso |
| `500 Internal Server Error` | E-mail já existe ou erro interno |

### Exemplo

```bash
curl -X POST http://localhost:8081/usuario \
  -H "Content-Type: application/json" \
  -d '{"nome": "João Silva", "email": "joao@email.com"}'
```

---

## GET /usuario

Busca um usuário pelo e-mail.

### Request

**Query Parameter:**

| Parâmetro | Tipo | Obrigatório | Descrição |
|---|---|---|---|
| `email` | string | sim | E-mail do usuário |

### Response

| Status | Descrição |
|---|---|
| `200 OK` | Usuário encontrado — retorna objeto JSON |
| `500 Internal Server Error` | E-mail não encontrado |

**Body de resposta (200):**

```json
{
  "id": 1,
  "nome": "João Silva",
  "email": "joao@email.com"
}
```

### Exemplo

```bash
curl "http://localhost:8081/usuario?email=joao@email.com"
```

---

## PUT /usuario

Atualiza os dados de um usuário existente por ID. Campos não informados (ou `null`) preservam o valor atual.

### Request

**Query Parameter:**

| Parâmetro | Tipo | Obrigatório | Descrição |
|---|---|---|---|
| `id` | integer | sim | ID do usuário |

**Body** (JSON — campos opcionais):

```json
{
  "nome": "João Santos",
  "email": "joao.santos@email.com"
}
```

### Response

| Status | Descrição |
|---|---|
| `200 OK` | Usuário atualizado com sucesso |
| `500 Internal Server Error` | ID não encontrado ou erro interno |

### Exemplo

```bash
curl -X PUT "http://localhost:8081/usuario?id=1" \
  -H "Content-Type: application/json" \
  -d '{"nome": "João Santos"}'
```

---

## DELETE /usuario

Remove um usuário pelo e-mail.

### Request

**Query Parameter:**

| Parâmetro | Tipo | Obrigatório | Descrição |
|---|---|---|---|
| `email` | string | sim | E-mail do usuário a ser removido |

### Response

| Status | Descrição |
|---|---|
| `200 OK` | Usuário removido com sucesso |
| `500 Internal Server Error` | Erro interno |

### Exemplo

```bash
curl -X DELETE "http://localhost:8081/usuario?email=joao@email.com"
```

---

## Códigos de resposta

| Código | Significado |
|---|---|
| `200 OK` | Operação realizada com sucesso |
| `500 Internal Server Error` | Erro de negócio (ex: e-mail não encontrado) ou erro inesperado |

> **Nota:** A versão atual retorna `500` para erros de negócio (e-mail/ID não encontrado). Uma próxima iteração deve mapear esses casos para `404 Not Found` usando `@ControllerAdvice`.
