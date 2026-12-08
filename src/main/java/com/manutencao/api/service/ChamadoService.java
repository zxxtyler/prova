package com.manutencao.api.service;

import com.manutencao.api.dto.ChamadoRequestDTO;
import com.manutencao.api.dto.ChamadoResponseDTO;
import com.manutencao.api.dto.ChamadoUpdateDTO;
import com.manutencao.api.exception.ResourceNotFoundException;
import com.manutencao.api.model.Categoria;
import com.manutencao.api.model.Chamado;
import com.manutencao.api.model.StatusChamado;
import com.manutencao.api.repository.CategoriaRepository;
import com.manutencao.api.repository.ChamadoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class ChamadoService {

    private final ChamadoRepository chamadoRepository;
    private final CategoriaRepository categoriaRepository;

    public ChamadoService(ChamadoRepository chamadoRepository, CategoriaRepository categoriaRepository) {
        this.chamadoRepository = chamadoRepository;
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public ChamadoResponseDTO cadastrar(ChamadoRequestDTO requisicao) {
        Categoria categoria = buscarCategoria(requisicao.categoriaId());
        Chamado chamado = requisicao.paraEntidade(categoria);
        chamado.setStatus(StatusChamado.ABERTO);
        chamado.setDataAbertura(LocalDateTime.now());
        return ChamadoResponseDTO.deEntidade(chamadoRepository.save(chamado));
    }

    @Transactional(readOnly = true)
    public List<ChamadoResponseDTO> listarTodos() {
        return chamadoRepository.findAll().stream()
                .map(ChamadoResponseDTO::deEntidade)
                .toList();
    }

    @Transactional(readOnly = true)
    public ChamadoResponseDTO buscarPorId(Long id) {
        return ChamadoResponseDTO.deEntidade(buscarChamado(id));
    }

    @Transactional
    public ChamadoResponseDTO atualizar(Long id, ChamadoUpdateDTO requisicao) {
        Chamado chamado = buscarChamado(id);
        Categoria categoria = buscarCategoria(requisicao.categoriaId());
        chamado.setTitulo(requisicao.titulo());
        chamado.setDescricao(requisicao.descricao());
        chamado.setLocal(requisicao.local());
        chamado.setPrioridade(requisicao.prioridade());
        chamado.setCategoria(categoria);
        if (requisicao.status() != null) {
            chamado.setStatus(requisicao.status());
        }
        return ChamadoResponseDTO.deEntidade(chamadoRepository.save(chamado));
    }

    @Transactional
    public void excluir(Long id) {
        Chamado chamado = buscarChamado(id);
        chamadoRepository.delete(chamado);
    }

    private Chamado buscarChamado(Long id) {
        return chamadoRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Chamado não encontrado com o id " + id));
    }

    private Categoria buscarCategoria(Long id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Categoria não encontrada com o id " + id));
    }
}
