package com.patricia.biblioteca_api.controller;

import com.patricia.biblioteca_api.model.EstadoLibro;
import com.patricia.biblioteca_api.model.Libro;
import com.patricia.biblioteca_api.service.LibroService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;



@RestController 
@RequestMapping ("/libros")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService){
        this.libroService = libroService;
    }

    @GetMapping
    public ResponseEntity<List<Libro>> listarLibros(
        @RequestParam(required = false) EstadoLibro estado,
        @RequestParam(required = false) String genero) {
      return ResponseEntity.ok(libroService.listarLibros(estado, genero));
    }

    @GetMapping("{/id}")
    public ResponseEntity<Libro> obtenerLibro(@PathVariable Long id){
        return ResponseEntity.ok(libroService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Libro> crearLibro(@Valid @RequestBody Libro libro) {
        Libro creado = libroService.crearLibro(libro);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }
    
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizarLibro(
            @PathVariable Long id,
            @Valid @RequestBody Libro libro) {
        return ResponseEntity.ok(libroService.actualizarLibro(id, libro));
    }

    @PatchMapping("/{id}/prestar")
    public ResponseEntity<Libro> prestarLibro(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.prestarLibro(id));
    }

    @PatchMapping("/{id}/devolver")
    public ResponseEntity<Libro> devolverLibro(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.devolverLibro(id));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminarLibro(@PathVariable Long id) {
        libroService.eliminarLibro(id);
        return ResponseEntity.noContent().build();
    }
    
}
