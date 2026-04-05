package com.alkemy.springedumanager.service;

import com.alkemy.springedumanager.model.Estudiante;

import java.util.List;
import java.util.Optional;

public interface EstudianteService {

    List<Estudiante> listarTodos();

    Optional<Estudiante> buscarPorId(Long id);

    Estudiante guardar(Estudiante estudiante);

    void eliminar(Long id);

    boolean existeEmail(String email);

    boolean existeDni(String dni);
}
