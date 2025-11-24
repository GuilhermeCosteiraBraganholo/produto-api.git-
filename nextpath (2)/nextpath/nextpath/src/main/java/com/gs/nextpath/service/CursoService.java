package com.gs.nextpath.service;

import com.gs.nextpath.model.Curso;
import com.gs.nextpath.repository.CursoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CursoService {

    private final CursoRepository cursoRepository;

    @Transactional
    public Curso salvar(Curso curso) {
        return cursoRepository.save(curso);
    }

    @Transactional(readOnly = true)
    public Page<Curso> listar(Pageable pageable) {
        return cursoRepository.findAll(pageable);
    }
}
