package com.patricia.biblioteca_api.repository;

import com.patricia.biblioteca_api.model.EstadoLibro;
import com.patricia.biblioteca_api.model.Libro;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    List<Libro> findByEstado(EstadoLibro estado);

    List<Libro> findByGeneroIgnoreCase(String genero);

    List<Libro> findByEstadoAndGeneroIgnoreCase(EstadoLibro estado, String genero);

}
