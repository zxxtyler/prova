package com.manutencao.api.dto;

import com.manutencao.api.model.Categoria;
import com.manutencao.api.model.Chamado;
import com.manutencao.api.model.Prioridade;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChamadoRequestDTO(
        @NotBlank(message = "O título do chamado é obrigatório")
        String titulo,
        String descricao,
        @NotBlank(message = "O local do chamado é obrigatório")
        String local,
        @NotNull(message = "A prioridade é obrigatória")
        Prioridade prioridade,
        @NotNull(message = "A categoria é obrigatória")
        Long categoriaId
) {

    public Chamado paraEntidade(Categoria categoria) {
        Chamado chamado = new Chamado();
        chamado.setTitulo(titulo);
        chamado.setDescricao(descricao);
        chamado.setLocal(local);
        chamado.setPrioridade(prioridade);
        chamado.setCategoria(categoria);
        return chamado;
    }
}
