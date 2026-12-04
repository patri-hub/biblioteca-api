package com.patricia.biblioteca_api.service;

import com.patricia.biblioteca_api.model.EstadoLibro;
import com.patricia.biblioteca_api.model.Libro;
import com.patricia.biblioteca_api.repository.LibroRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository libroRepository;

    public LibroService(LibroRepository libroRepository){
        this.libroRepository = libroRepository;
    }

    public List<Libro> listarLibros(EstadoLibro estado, String genero){
        if (estado != null && genero !=null && !genero.isBlank()){
            return libroRepository.findByEstadoAndGeneroIgnoreCase(estado, genero.trim());
        }
        if (estado !=null){
            return libroRepository.findByEstado(estado);
        } 
        if (genero != null && !genero.isBlank()){
            return libroRepository.findByGeneroIgnoreCase(genero.trim());
        }
        return libroRepository.findAll();
    }

    public Libro buscarPorId (Long id){
        return libroRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("No existe ningún libro con el id" + id));
    }

    public Libro crearLibro(Libro libro){
        libro.setId(null);
        if(libro.getEstado() == null) {
            libro.setEstado(EstadoLibro.DISPONIBLE);
        }
        return libroRepository.save(libro);
    }

    public Libro actualizarLibro(Long id, Libro datosActualizados){
        Libro libroExistence = buscarPorId(id);
        libroExistence.setTitulo(datosActualizados.getTitulo());
        libroExistence.setAutor(datosActualizados.getAutor());
        libroExistence.setGenero(datosActualizados.getGenero());
        if(datosActualizados.getEstado() != null){
            libroExistence.setEstado(datosActualizados.getEstado());
        }
        return libroRepository.save(libroExistence);
    }
    
    public Libro prestarLibro(Long id){
        Libro libro = buscarPorId(id);
        if(libro.getEstado() == EstadoLibro.PRESTADO){
            throw new IllegalStateException("El libro con id"+ id +"ya está prestado");
        }
        libro.setEstado(EstadoLibro.PRESTADO);
        return libroRepository.save(libro);
    }

    public Libro devolverLibro(Long id) {
        Libro libro = buscarPorId(id);
        if (libro.getEstado() == EstadoLibro.DISPONIBLE) {
            throw new IllegalStateException("El libro con id " + id + " ya está disponible");
        }
        libro.setEstado(EstadoLibro.DISPONIBLE);
        return libroRepository.save(libro);
    }

    public void eliminarLibro(Long id) {
        Libro libro = buscarPorId(id);
        libroRepository.delete(libro);
    }
}
