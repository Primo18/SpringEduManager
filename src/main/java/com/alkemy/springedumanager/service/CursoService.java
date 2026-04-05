package com.alkemy.springedumanager.service;

import com.alkemy.springedumanager.model.Curso;

import java.util.List;
import java.util.Optional;

public interface CursoService {

    List<Curso> listarTodos();

    Optional<Curso> buscarPorId(Long id);

    Curso guardar(Curso curso);

    void eliminar(Long id);
}
