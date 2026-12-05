package com.senai.restaurante.enums;

import lombok.Getter;

@Getter
public enum CategoriaEnum {
    ENTRADA("Entrada"),
    PRATO_PRINCIPAL("Prato principal"),
    SOBREMESA("Sobremesa"),
    BEBIDA("Bebida");

    private final String descricao;

    CategoriaEnum(String descricao) {
        this.descricao = descricao;
    }

}
