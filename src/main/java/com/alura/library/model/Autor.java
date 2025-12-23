package com.alura.library.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "autores")
public class Autor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    private Integer birthYear;
    private Integer deathYear;

    @ManyToMany(mappedBy = "autores", fetch = FetchType.EAGER)
    private List<Libro> libros;

    public Autor() {
    }

    public Autor(String nombre, Integer birthYear, Integer deathYear) {
        this.nombre = nombre;
        this.birthYear = birthYear;
        this.deathYear = deathYear;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Integer getBirthYear() {
        return birthYear;
    }

    public void setBirthYear(Integer birthYear) {
        this.birthYear = birthYear;
    }

    public Integer getDeathYear() {
        return deathYear;
    }

    public void setDeathYear(Integer deathYear) {
        this.deathYear = deathYear;
    }

    public List<Libro> getLibros() {
        return libros;
    }

    public void setLibros(List<Libro> libros) {
        this.libros = libros;
    }

    @Override
    public String toString() {
        String nacimiento = (birthYear != null) ? birthYear.toString() : "desconocido";
        String muerte = (deathYear != null) ? deathYear.toString() : "desconocido";

        return String.format("Autor: %s (%s - %s)", nombre, nacimiento, muerte);
    }

    // Método adicional para mostrar también los libros
    public String toStringConLibros() {
        String nacimiento = (birthYear != null) ? birthYear.toString() : "desconocido";
        String muerte = (deathYear != null) ? deathYear.toString() : "desconocido";

        String librosStr = (libros != null && !libros.isEmpty())
                ? libros.stream()
                .map(Libro::getTitulo)
                .reduce((a, b) -> a + ", " + b)
                .orElse("Sin libros")
                : "Sin libros";

        return String.format("Autor: %s (%s - %s) | Libros: %s",
                nombre, nacimiento, muerte, librosStr);
    }

}