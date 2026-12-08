package com.manutencao.api.service;

import com.manutencao.api.dto.CategoriaRequestDTO;
import com.manutencao.api.dto.CategoriaResponseDTO;
import com.manutencao.api.model.Categoria;
import com.manutencao.api.repository.CategoriaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    @Transactional
    public CategoriaResponseDTO cadastrar(CategoriaRequestDTO requisicao) {
        Categoria categoria = categoriaRepository.save(requisicao.paraEntidade());
        return CategoriaResponseDTO.deEntidade(categoria);
    }

    @Transactional(readOnly = true)
    public List<CategoriaResponseDTO> listarTodas() {
        return categoriaRepository.findAll().stream()
                .map(CategoriaResponseDTO::deEntidade)
                .toList();
    }
}
