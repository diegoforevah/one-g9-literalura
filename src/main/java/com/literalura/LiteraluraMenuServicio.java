package com.literalura;

import com.literalura.entity.AutorEnt;
import com.literalura.entity.LibroEnt;
import com.literalura.model.AutorDataDTO;
import com.literalura.model.LibroDataDTO;
import com.literalura.model.Resultados;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.literalura.repository.AutorRepo;
import com.literalura.repository.LibroRepo;
import com.literalura.service.DataConverter;
import com.literalura.service.GutendexAPI;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class LiteraluraMenuServicio {
    @Autowired
    private LibroRepo libroRepository;
    @Autowired
    private AutorRepo autorRepository;

    private GutendexAPI api = new GutendexAPI();
    private DataConverter converter = new DataConverter();

    private String json;

    private Optional<LibroDataDTO> obtenerLibroData(String titulo) {
        Resultados data = converter.getData(json, Resultados.class);
        return data.libroDataList().stream()
                .filter(libro -> libro.titulo().toUpperCase()
                        .contains(titulo.toUpperCase()))
                .findFirst();
    }

    public String buscarLibroPorTitulo(String titulo) {
        json = api.BuscarLibroPorTitulo(titulo);
        Optional<LibroDataDTO> libroOpt = obtenerLibroData(titulo);

        if (libroOpt.isEmpty()) return "No se encontraron libros para tu búsqueda.\n";

        LibroDataDTO libro = libroOpt.get();

        Optional<LibroEnt> libroExistente = libroRepository.findByTituloContainsIgnoreCase(libro.titulo());

        if (libroExistente.isPresent())
            return "El libro ya se encuentra registrado:\n" + libroExistente.get();

        LibroEnt nuevoLibro = new LibroEnt(libro);

        if (!libro.autores().isEmpty()) {
            AutorDataDTO datosAutor = libro.autores().getFirst();

            AutorEnt autor = autorRepository.findByNombreIgnoreCase(datosAutor.nombre())
                    .orElseGet(() -> new AutorEnt(datosAutor));

            nuevoLibro.setAutores(autor);
        }

        libroRepository.save(nuevoLibro);

        return "Libro guardado correctamente:\n\n" + nuevoLibro+"\n";
    }

    public String listarLibros() {
        List<LibroEnt> libros = libroRepository.findAll();

        if (libros.isEmpty()) {
            return "No hay libros registrados en la base de datos.\n";
        }

        StringBuilder sb = new StringBuilder("----- LIBROS REGISTRADOS -----\n");
        libros.forEach(l -> sb.append(l.toString()).append("\n"));

        return sb.toString();
    }

    public String listarAutores() {
        List<AutorEnt> autores = autorRepository.findAll();

        if (autores.isEmpty()) {
            return "No hay autores registrados.\n";
        }

        StringBuilder sb = new StringBuilder("\n----- AUTORES REGISTRADOS -----\n");
        for (AutorEnt autor : autores) {
            sb.append("----- AUTOR -----\n");
            sb.append("Autor: ").append(autor.getNombre()).append("\n");
            sb.append("Fecha de nacimiento: ").append(autor.getFechaNacimiento()).append("\n");
            sb.append("Fecha de fallecimiento: ").append(autor.getFechaMuerte()).append("\n");

            String libros = autor.getLibros().stream()
                    .map(LibroEnt::getTitulo)
                    .collect(Collectors.joining(", "));

            sb.append("Libros: [ ").append(libros).append(" ]\n");
            sb.append("-----------------\n");
        }
        return sb.toString();
    }

    public String listarAutoresVivosDeYear(String input) {
        int year;
        try {
            year = Integer.parseInt(input);
        } catch (NumberFormatException e) {
            return "Error: El año ingresado no es válido. Debe ser un número entero.\n";
        }
        List<AutorEnt> autores = autorRepository.buscarAutoresVivosEnYear(year);
        if (autores.isEmpty()) {
            return "No se encontraron autores vivos en el año " + year;
        }
        StringBuilder sb = new StringBuilder("----- AUTORES VIVOS EN EL AÑO " + year + " -----\n");
        autores.forEach(a -> sb.append(a.toString()).append("\n"));
        return sb.toString();
    }

    public String listarLibrosPorIdioma(String input) {
        List<LibroEnt> libros = libroRepository.findByIdioma(input);
        if (libros.isEmpty()) {
            return "No se encontraron libros en el idioma: " + input + "\n";
        }
        StringBuilder sb = new StringBuilder("----- LIBROS EN IDIOMA [" + input + "] -----\n");
        libros.forEach(l -> sb.append(l.toString()).append("\n"));
        return sb.toString();
    }
}
