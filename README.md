# Cadastro de Usuário

API REST para gerenciamento de usuários construída com Spring Boot 3.5 e Java 26.

## Arquitetura

![Arquitetura do Projeto](src/img/arquitetura.svg)

## Demo

### Requisições HTTP

![Requisição HTTP](src/img/printrequesitcaoHTTpie.jpeg)

### H2 Database Console

![Console H2](src/img/h2_console.jpeg)


### Swagger Ui 

![Swagger Ui](src/img/swagger.jpeg)

## Tecnologias

| Tecnologia | Versão |
|---|---|
| Java | 26 |
| Spring Boot | 3.5.0 |
| Spring Data JPA | 3.5.0 |
| Hibernate | (gerenciado pelo Spring Boot) |
| H2 Database | in-memory |
| Lombok | (gerenciado pelo Spring Boot) |
| Maven | 3.8+ |

## Pré-requisitos

- Java 26+
- Maven 3.8+

## Como executar

```bash
# Clonar o repositório
git clone <url-do-repositorio>
cd cadastro-usuario

# Compilar e executar
mvn spring-boot:run
```

A aplicação sobe na porta **8081**.

## Endpoints da API

Base URL: `http://localhost:8081/usuario`

| Método | Endpoint | Parâmetros | Descrição |
|---|---|---|---|
| `POST` | `/usuario` | Body: JSON do usuário | Cadastrar novo usuário |
| `GET` | `/usuario` | Query: `email` | Buscar usuário por e-mail |
| `PUT` | `/usuario` | Query: `id` + Body: JSON | Atualizar usuário por ID |
| `DELETE` | `/usuario` | Query: `email` | Deletar usuário por e-mail |

### Exemplos de uso

**Cadastrar usuário**
```bash
curl -X POST http://localhost:8081/usuario \
  -H "Content-Type: application/json" \
  -d '{"nome": "João Silva", "email": "joao@email.com"}'
```

**Buscar usuário**
```bash
curl "http://localhost:8081/usuario?email=joao@email.com"
```

**Atualizar usuário**
```bash
curl -X PUT "http://localhost:8081/usuario?id=1" \
  -H "Content-Type: application/json" \
  -d '{"nome": "João Santos"}'
```

**Deletar usuário**
```bash
curl -X DELETE "http://localhost:8081/usuario?email=joao@email.com"
```

## Console H2

Acesse o banco de dados em memória via navegador:

```
URL:      http://localhost:8081/h2-console
JDBC URL: jdbc:h2:mem:usuarios
Usuário:  sa
Senha:    (vazio)
```

## Estrutura do projeto

```
src/
└── main/
    ├── java/com/issufibadji/cadastro_usuario/
    │   ├── CadastroUsuarioApplication.java
    │   ├── controller/
    │   │   └── UsuarioController.java
    │   ├── business/
    │   │   └── UsuarioService.java
    │   └── infrastructure/
    │       ├── entitys/
    │       │   └── Usuario.java
    │       └── repository/
    │           └── UsuarioRepository.java
    └── resources/
        └── application.properties
```

## Documentação

- [Arquitetura](docs/arquitetura.md)
- [Modelo de Dados](docs/modelo-dados.md)
- [API Reference](docs/api.md)
