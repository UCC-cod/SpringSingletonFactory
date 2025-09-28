package com.example.SpringbootBasic.factories;

import com.example.SpringbootBasic.entities.Libro;
import org.springframework.stereotype.Component;

@Component
public class LibroFactory {
    public Libro create(String titulo, double precio, String tipo) {
        Libro libro = new Libro();
        libro.setTitulo(titulo);
        libro.setPrecio(precio);
        libro.setTipo(tipo);

        switch (tipo.toLowerCase()) {
            case "novela":
                libro.setPrecio(libro.getPrecio() * 1.10);
                break;
            case "ciencia":
                libro.setPrecio(libro.getPrecio() * 1.05);
                break;
            case "historia":
                libro.setPrecio(libro.getPrecio() * 1.08);
                break;
            default:
                libro.setPrecio(precio);
                break;
        }

        return libro;
    }
}
