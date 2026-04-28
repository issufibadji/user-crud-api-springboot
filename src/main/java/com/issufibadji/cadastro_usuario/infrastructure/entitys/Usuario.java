package com.issufibadji.cadastro_usuario.infrastructure.entitys;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name = "usuario")
@Entity
@Schema(description = "Dados do usuário")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Schema(description = "ID gerado automaticamente", accessMode = Schema.AccessMode.READ_ONLY)
    private Integer id;

    @Column(name = "email", unique = true)
    @Schema(description = "E-mail do usuário (único)", example = "joao@email.com")
    private String email;

    @Column(name = "nome")
    @Schema(description = "Nome completo do usuário", example = "João Silva")
    private String nome;
}
