package com.alura.library.model;

import jakarta.persistence.*;

import java.util.List;

@Entity
@Table(name = "libros")
public class Libro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String titulo;

    @ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    @JoinTable(
            name = "libro_autores",
            joinColumns = @JoinColumn(name = "libro_id"),
            inverseJoinColumns = @JoinColumn(name = "autor_id")
    )
    private List<Autor> autores;

    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(name = "libro_idiomas", joinColumns = @JoinColumn(name = "libro_id"))
    @Column(name = "idioma")
    private List<String> idiomas;

    private Integer numeroDeDescargas;

    public Libro() {
    }

    public Libro(LibroDTO datosLibro) {
        this.titulo = datosLibro.titulo();
        this.numeroDeDescargas = datosLibro.numeroDeDescargas();

        // Mapear autores desde DTO
        if (datosLibro.autores() != null) {
            this.autores = datosLibro.autores().stream()
                    .map(dto -> new Autor(dto.nombre(), dto.birthYear(), dto.deathYear()))
                    .toList();
        }

        // Mapear idiomas desde DTO
        this.idiomas = datosLibro.idiomas();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public List<Autor> getAutores() {
        return autores;
    }

    public void setAutores(List<Autor> autores) {
        this.autores = autores;
    }

    public List<String> getIdiomas() {
        return idiomas;
    }

    public void setIdiomas(List<String> idiomas) {
        this.idiomas = idiomas;
    }

    public Integer getNumeroDeDescargas() {
        return numeroDeDescargas;
    }

    public void setNumeroDeDescargas(Integer numeroDeDescargas) {
        this.numeroDeDescargas = numeroDeDescargas;
    }

    @Override
    public String toString() {
        String autoresStr = (autores != null && !autores.isEmpty())
                ? autores.stream()
                .map(Autor::toString) // usa el toString de Autor
                .reduce((a, b) -> a + "; " + b)
                .orElse("Sin autores")
                : "Sin autores";

        String idiomasStr = (idiomas != null && !idiomas.isEmpty())
                ? String.join(", ", idiomas)
                : "Sin idiomas";

        return String.format("""
            -----------------------------------------------------------------------
            Titulo: %s
            Autor/es: %s
            Idioma(s): %s
            -----------------------------------------------------------------------
            """, titulo, autoresStr, idiomasStr);

    }
}