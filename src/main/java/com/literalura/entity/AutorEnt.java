package com.literalura.entity;

import jakarta.persistence.*;
import com.literalura.model.AutorDataDTO;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "autores")
public class AutorEnt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nombre;
    private Integer fechaNacimiento;
    private Integer fechaMuerte;

    @OneToMany(mappedBy = "autor", cascade = CascadeType.ALL, fetch = FetchType.EAGER)
    private List<LibroEnt> libros = new ArrayList<>();

    public AutorEnt() {}

    public AutorEnt(AutorDataDTO d) {
        this.nombre = d.nombre();
        this.fechaNacimiento = d.fechaNacimiento();
        this.fechaMuerte = d.fechaMuerte();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public Integer getFechaNacimiento() { return fechaNacimiento; }
    public void setFechaNacimiento(Integer fechaNacimiento) { this.fechaNacimiento = fechaNacimiento; }

    public Integer getFechaMuerte() { return fechaMuerte; }
    public void setFechaMuerte(Integer fechaMuerte) { this.fechaMuerte = fechaMuerte; }

    public List<LibroEnt> getLibros() { return libros; }
    public void setLibros(List<LibroEnt> libros) {
        libros.forEach(l -> l.setAutores(this));
        this.libros = libros;
    }

    @Override
    public String toString() {
        return String.format("----- AUTOR -----\nAutor: %s (%s - %s)\n-----------------", nombre, fechaNacimiento, fechaMuerte);
    }
}