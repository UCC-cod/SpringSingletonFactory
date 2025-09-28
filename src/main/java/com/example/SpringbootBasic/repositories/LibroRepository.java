package com.example.SpringbootBasic.repositories;

import com.example.SpringbootBasic.entities.Libro;
import org.springframework.beans.factory.config.ConfigurableBeanFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Repository
@Scope(ConfigurableBeanFactory.SCOPE_SINGLETON)
public class LibroRepository {
    private final List<Libro> libros = new ArrayList<>();
    private long nextId = 1;

    public Libro Save(Libro libro) {
        if(libro.getId() == null) {
            libro.setId(nextId++);
            libros.add(libro);
        }
        return libro;
    }

    public List<Libro> findAll() {
        return libros;
    }

    public Optional<Libro> findById(Long id) {
        return libros.stream().filter(libro -> libro.getId().equals(id)).findFirst();
    }
}
