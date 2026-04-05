package com.alkemy.springedumanager.repository;

import com.alkemy.springedumanager.model.Estudiante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface EstudianteRepository extends JpaRepository<Estudiante, Long> {

    Optional<Estudiante> findByEmail(String email);

    Optional<Estudiante> findByDni(String dni);

    boolean existsByEmail(String email);

    boolean existsByDni(String dni);
}
