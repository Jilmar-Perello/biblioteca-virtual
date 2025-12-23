package com.alura.library.repository;

import com.alura.library.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {
    @Query("SELECT a FROM Autor a " +
            "WHERE a.birthYear IS NOT NULL AND a.birthYear <= :anio " +
            "AND (a.deathYear IS NULL OR a.deathYear > :anio)")
    List<Autor> findAutoresVivosHasta(@Param("anio") Integer anio);

}
