package com.senai.restaurante.model;

import com.senai.restaurante.enums.CategoriaEnum;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Prato {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Informe o nome do Prato")
    @Column(length = 100, nullable = false)
    private String nome;

    @Column(length = 255)
    private String descricao;

    @NotNull(message = "Informe o preço!")
    @Positive(message = "O preço deve ser maior do que Zero!")
    @Column(nullable = false)
    private Double preco;

    @Enumerated(EnumType.STRING)
    @NotNull(message = "Informe a Categoria")
    @Column(length = 100, nullable = false)
    private CategoriaEnum categoria;

    @Column(nullable = false)
    private Boolean disponivel = true;
}
