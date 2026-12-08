package com.manutencao.api.dto;

import com.manutencao.api.model.Categoria;

public record CategoriaResumoDTO(
        Long id,
        String nome
) {

    public static CategoriaResumoDTO deEntidade(Categoria categoria) {
        return new CategoriaResumoDTO(categoria.getId(), categoria.getNome());
    }
}
