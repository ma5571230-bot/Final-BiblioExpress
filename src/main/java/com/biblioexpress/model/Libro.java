package com.biblioexpress.model;

public class Libro extends Material {
    private String autor;

    public Libro(String codigo, String titulo, boolean disponible, String autor) {
        super(codigo, titulo, disponible);
        this.autor = autor;
    }

    public String getAutor() { return autor; }
}