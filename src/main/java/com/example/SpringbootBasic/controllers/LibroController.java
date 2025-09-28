package com.example.SpringbootBasic.controllers;

import com.example.SpringbootBasic.entities.Libro;
import com.example.SpringbootBasic.services.LibroService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/libros")
public class LibroController {

    private final LibroService libroService;

    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    @PostMapping("/crear")
    public ResponseEntity<Libro> crearLibro(@RequestParam String titulo, @RequestParam double precio, @RequestParam String tipo) {
        Libro nuevo = libroService.createLibro(titulo, precio, tipo);
        return ResponseEntity.ok(nuevo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<Libro> obtenerLibroPorId(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.getLibroById(id));
    }

    @GetMapping("/{id}/precio")
    public ResponseEntity<String> obtenerPrecioLibro(@PathVariable Long id) {
        double precio = libroService.getPrecioLibro(id);
        return ResponseEntity.ok("El precio del libro con ID " + id + " es: " + precio);
    }
}
