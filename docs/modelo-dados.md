# Modelo de Dados

## Entidade: Usuario

Mapeada para a tabela `usuario` no banco H2.

### Diagrama

```
┌──────────────────────────┐
│         usuario          │
├──────────────────────────┤
│ id    INTEGER  PK  AUTO  │
│ email VARCHAR  UNIQUE    │
│ nome  VARCHAR            │
└──────────────────────────┘
```

### Campos

| Campo | Tipo Java | Tipo SQL | Restrições | Descrição |
|---|---|---|---|---|
| `id` | `Integer` | `INTEGER` | PK, AUTO | Identificador único gerado automaticamente |
| `email` | `String` | `VARCHAR` | UNIQUE, NOT NULL | E-mail do usuário (chave de busca) |
| `nome` | `String` | `VARCHAR` | — | Nome completo do usuário |

### Mapeamento JPA

```java
@Entity
@Table(name = "usuario")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "nome")
    private String nome;
}
```

---

## Exemplo de JSON (entrada/saída)

```json
{
  "id": 1,
  "nome": "João Silva",
  "email": "joao@email.com"
}
```

> No POST o campo `id` é ignorado (gerado pelo banco). No PUT apenas os campos informados são atualizados; campos `null` preservam o valor existente.

---

## Banco de dados

| Propriedade | Valor |
|---|---|
| Tipo | H2 (in-memory) |
| Nome do banco | `usuarios` |
| JDBC URL | `jdbc:h2:mem:usuarios` |
| Schema | gerado automaticamente pelo Hibernate (`create-drop`) |
| Console Web | `http://localhost:8081/h2-console` |

O schema é criado automaticamente ao iniciar a aplicação e destruído ao encerrá-la (comportamento padrão do H2 in-memory com Spring Boot).
