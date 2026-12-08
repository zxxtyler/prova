package com.manutencao.api.dto;

import com.manutencao.api.model.Categoria;

public record CategoriaResponseDTO(
        Long id,
        String nome,
        String descricao
) {

    public static CategoriaResponseDTO deEntidade(Categoria categoria) {
        return new CategoriaResponseDTO(categoria.getId(), categoria.getNome(), categoria.getDescricao());
    }
}
