package com.literalura.entity;

import jakarta.persistence.*;
import com.literalura.model.LibroDataDTO;

@Entity
@Table(name = "libros")
public class LibroEnt {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(unique = true)
    private String titulo;
    private String idioma;
    private Integer numeroDescargas;

    @ManyToOne(cascade = CascadeType.PERSIST)
    @JoinColumn(name = "autor_id")
    private AutorEnt autor;

    public LibroEnt() {}

    public LibroEnt(LibroDataDTO d) {
        this.titulo = d.titulo();
        this.idioma = d.idiomas().isEmpty() ? "Desconocido" : d.idiomas().getFirst();
        this.numeroDescargas = d.nroDescargas().intValue();
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }

    public Integer getNumeroDescargas() { return numeroDescargas; }
    public void setNumeroDescargas(Integer numeroDescargas) { this.numeroDescargas = numeroDescargas; }

    public AutorEnt getAutor() { return autor; }
    public void setAutores(AutorEnt autor) { this.autor = autor; }

    @Override
    public String toString() {
        String nombreAutor = (autor != null) ? autor.getNombre() : "Desconocido";
        return String.format("----- LIBRO -----\nTítulo: %s\nAutor: %s\nIdioma: %s\nDescargas: %d\n-----------------",
                titulo, nombreAutor, idioma, numeroDescargas);
    }
}
