package com.manutencao.api.dto;

import com.manutencao.api.model.Prioridade;
import com.manutencao.api.model.StatusChamado;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ChamadoUpdateDTO(
        @NotBlank(message = "O título do chamado é obrigatório")
        String titulo,
        String descricao,
        @NotBlank(message = "O local do chamado é obrigatório")
        String local,
        @NotNull(message = "A prioridade é obrigatória")
        Prioridade prioridade,
        StatusChamado status,
        @NotNull(message = "A categoria é obrigatória")
        Long categoriaId
) {
}
