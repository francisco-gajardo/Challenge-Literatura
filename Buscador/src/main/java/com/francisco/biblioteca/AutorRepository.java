package com.ulises.biblioteca.repository;

import com.ulises.biblioteca.model.Autor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface AutorRepository extends JpaRepository<Autor, Long> {

    // Autores vivos en un año dado: nacimiento <= año y (muerte es null o muerte >= año)
    @Query("SELECT a FROM Autor a WHERE a.anioNacimiento <= :anio AND (a.anioMuerte IS NULL OR a.anioMuerte >= :anio)")
    List<Autor> findAutoresVivosEnAnio(@Param("anio") Integer anio);
}
