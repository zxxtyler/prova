package com.manutencao.api.dto;

import com.manutencao.api.model.Chamado;
import com.manutencao.api.model.Prioridade;
import com.manutencao.api.model.StatusChamado;

import java.time.LocalDateTime;

public record ChamadoResponseDTO(
        Long id,
        String titulo,
        String descricao,
        String local,
        Prioridade prioridade,
        StatusChamado status,
        LocalDateTime dataAbertura,
        CategoriaResumoDTO categoria
) {

    public static ChamadoResponseDTO deEntidade(Chamado chamado) {
        return new ChamadoResponseDTO(
                chamado.getId(),
                chamado.getTitulo(),
                chamado.getDescricao(),
                chamado.getLocal(),
                chamado.getPrioridade(),
                chamado.getStatus(),
                chamado.getDataAbertura(),
                CategoriaResumoDTO.deEntidade(chamado.getCategoria())
        );
    }
}
