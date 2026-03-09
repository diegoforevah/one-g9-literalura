package com.literalura.repository;

import com.literalura.entity.AutorEnt;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface AutorRepo extends JpaRepository<AutorEnt, Long> {
    Optional<AutorEnt> findByNombreIgnoreCase(String nombre);
    @Query("SELECT a FROM AutorEnt a WHERE a.fechaNacimiento <= :year AND (a.fechaMuerte IS NULL OR a.fechaMuerte >= :year)")
    List<AutorEnt> buscarAutoresVivosEnYear(Integer year);
}