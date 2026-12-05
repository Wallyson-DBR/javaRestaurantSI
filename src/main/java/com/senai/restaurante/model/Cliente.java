package com.senai.restaurante.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Cliente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Informe o nome do Cliente")
    @Column(length = 100, nullable = false)
    private String nome;

    @NotBlank(message = "Informe o telefone")
    @Column(length = 20, nullable = false)
    private String telefone;

    @Email(message = "Informe um e-mail válido")
    @Column(length = 120, unique = true)
    private String email;

    @Embedded
    private Endereco endereco = new Endereco();
}
