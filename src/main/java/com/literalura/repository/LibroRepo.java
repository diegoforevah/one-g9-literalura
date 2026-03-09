package com.literalura.repository;

import com.literalura.entity.LibroEnt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LibroRepo extends JpaRepository<LibroEnt, Long> {
    Optional<LibroEnt> findByTituloContainsIgnoreCase(String titulo);
    List<LibroEnt> findByIdioma(String idioma);
}