# Arquitetura do Projeto

## Visão Geral

O **cadastro-usuario** é uma API REST monolítica construída sobre o ecossistema Spring Boot 3.5, seguindo a arquitetura em camadas (Layered Architecture). Cada camada tem uma responsabilidade única e bem definida, comunicando-se apenas com a camada imediatamente inferior.

```
┌────────────────────────────────────────┐
│            Cliente HTTP                │
│      (curl / Postman / Browser)        │
└──────────────────┬─────────────────────┘
                   │ HTTP Request
┌──────────────────▼─────────────────────┐
│           Camada Controller            │
│         UsuarioController.java         │
│  Recebe requisições, delega ao service │
└──────────────────┬─────────────────────┘
                   │ Chamada de método
┌──────────────────▼─────────────────────┐
│           Camada Business              │
│          UsuarioService.java           │
│  Regras de negócio, validações         │
└──────────────────┬─────────────────────┘
                   │ Chamada de método
┌──────────────────▼─────────────────────┐
│         Camada Infrastructure          │
│         UsuarioRepository.java         │
│  Acesso ao banco de dados via JPA      │
└──────────────────┬─────────────────────┘
                   │ SQL gerado pelo Hibernate
┌──────────────────▼─────────────────────┐
│          H2 Database (in-memory)       │
│           Tabela: usuario              │
└────────────────────────────────────────┘
```

---

## Camadas

### Controller (`controller/`)

Ponto de entrada das requisições HTTP. Responsável por:

- Mapear rotas REST com `@RestController`
- Receber e desserializar o corpo da requisição
- Chamar o serviço correspondente
- Retornar a resposta com o status HTTP adequado

**Não contém** lógica de negócio.

### Business (`business/`)

Coração da aplicação. Responsável por:

- Implementar as regras de negócio
- Coordenar operações entre repositórios
- Lançar exceções de domínio quando necessário (ex: e-mail não encontrado)
- Aplicar lógica de atualização parcial (preserva campos não informados)

### Infrastructure (`infrastructure/`)

Contém tudo que é detalhe de implementação externo ao domínio:

- **`entitys/`** — Entidades JPA mapeadas para tabelas do banco
- **`repository/`** — Interfaces Spring Data JPA com queries derivadas e personalizadas

---

## Padrões utilizados

| Padrão | Onde é aplicado |
|---|---|
| Layered Architecture | Separação Controller → Service → Repository |
| Repository Pattern | `UsuarioRepository` abstrai o acesso ao banco |
| Builder Pattern | `Usuario.builder()` via Lombok `@Builder` |
| Constructor Injection | `UsuarioService` recebe `UsuarioRepository` via construtor |
| Derived Queries | `findByEmail`, `deleteByEmail` gerados pelo Spring Data |

---

## Fluxo de uma requisição (exemplo: buscar usuário)

```
GET /usuario?email=joao@email.com

1. UsuarioController.buscarUsuarioPorEmail("joao@email.com")
      │
2. UsuarioService.buscarUsuarioPorEmail("joao@email.com")
      │
3. UsuarioRepository.findByEmail("joao@email.com")
      │  → SELECT * FROM usuario WHERE email = 'joao@email.com'
      │
4. Optional<Usuario> retornado ao Service
      │  → lança RuntimeException se vazio
      │
5. Usuario retornado ao Controller
      │
6. ResponseEntity<Usuario> 200 OK com JSON ao cliente
```

---

## Stack e versões

| Componente | Versão |
|---|---|
| Java | 26 |
| Spring Boot | 3.5.0 |
| Spring MVC | 6.x (gerenciado pelo Boot) |
| Spring Data JPA | 3.5.0 |
| Hibernate | 6.x (gerenciado pelo Boot) |
| H2 | 2.x (gerenciado pelo Boot) |
| Lombok | gerenciado pelo Boot |

---

## Configuração da aplicação

Arquivo: `src/main/resources/application.properties`

```properties
spring.application.name=cadastro-usuario

# Servidor
server.port=8081

# Banco H2 in-memory
spring.datasource.url=jdbc:h2:mem:usuarios
spring.datasource.driverClassName=org.h2.Driver
spring.datasource.username=sa
spring.datasource.password=

# Console H2 (dev only)
spring.h2.console.enabled=true
spring.h2.console.path=/h2-console
```

> **Atenção:** o banco H2 in-memory é volátil — todos os dados são perdidos ao reiniciar a aplicação. Para produção, substitua por um banco persistente (PostgreSQL, MySQL, etc.).

---

## Decisões de design

- **H2 in-memory** — escolhido por ser zero-config para desenvolvimento/demo. Troca para banco externo requer apenas alterar as propriedades de datasource e adicionar o driver JDBC correspondente.
- **Entidade como DTO** — por ser um projeto de demonstração, a entidade `Usuario` é exposta diretamente na API. Em produção recomenda-se separar Entity de DTO/Request/Response.
- **RuntimeException genérica** — exceções de "não encontrado" usam `RuntimeException` diretamente. Em produção recomenda-se exceções customizadas com `@ControllerAdvice` para retornar `404 Not Found`.
