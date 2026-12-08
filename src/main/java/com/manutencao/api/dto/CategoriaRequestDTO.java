package com.manutencao.api.dto;

import com.manutencao.api.model.Categoria;
import jakarta.validation.constraints.NotBlank;

public record CategoriaRequestDTO(
        @NotBlank(message = "O nome da categoria é obrigatório")
        String nome,
        String descricao
) {

    public Categoria paraEntidade() {
        Categoria categoria = new Categoria();
        categoria.setNome(nome);
        categoria.setDescricao(descricao);
        return categoria;
    }
}
