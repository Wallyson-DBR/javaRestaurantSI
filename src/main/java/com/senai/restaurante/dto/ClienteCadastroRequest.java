package com.senai.restaurante.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;

public record ClienteCadastroRequest(
        @NotBlank(message = "Informe o nome do Cliente")
        String nome,

        @NotBlank(message = "Informe o telefone")
        String telefone,

        @Email(message = "Informe um e-mail válido")
        String email,

        @NotBlank(message = "Informe o CEP")
        @Pattern(regexp = "\\d{5}-?\\d{3}", message = "CEP inválido (use 00000-000 ou 8 dígitos)")
        String cep,

        String numero,
        String complemento
) {}