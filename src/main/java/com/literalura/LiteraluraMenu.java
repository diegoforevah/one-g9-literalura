package com.literalura;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.*;

import static java.lang.System.*;

@Component
public class LiteraluraMenu {
    @Autowired
    private LiteraluraMenuServicio servicio;

    private final Map<Integer, String> opciones = new LinkedHashMap<>();

    public LiteraluraMenu() {
        opciones.put(1, "Buscar libro por título");
        opciones.put(2, "Listar libros registrados");
        opciones.put(3, "Listar autores registrados");
        opciones.put(4, "Listar autores vivos en un determinado año");
        opciones.put(5, "Listar libros por idioma");
        opciones.put(0, "Salir");
    }

    public void Mostrar() {
        Scanner scanner = new Scanner(System.in);
        boolean seguir = true;

        imprimir("\n----- BIENVENID@ A LITERALURA -----\n\n");

        while (seguir) {
            opciones.forEach((id, menu) -> imprimir(id + " - " + menu + "\n"));

            int opc = seleccionar("Selecciona una opción: ", scanner);

            escoger(opc, scanner);

            if (opc == 0) {
                seguir = false;
            }
        }

        scanner.close();

        imprimirConSalto("Cerrando aplicación...\n");
        scanner.close();
    }

    private void imprimir(String texto) {
        out.printf(texto);
    }

    private void imprimirConSalto(String texto) {
        out.printf("\n" + texto);
    }

    private int seleccionar(String txt, Scanner scanner) {
        int opc;
        imprimir("\n");

        while (true) {
            try {
                imprimir(txt);
                opc = Integer.parseInt(scanner.next());
                scanner.nextLine();

                if (opciones.containsKey(opc)) {
                    return opc;
                }
            } catch (NumberFormatException _) {
                scanner.nextLine();
            }
        }
    }

    private void escoger(int opc, Scanner scanner) {
        String respuesta = "";
        switch (opc) {
            case 1:
                imprimirConSalto("Ingresa el título del libro que deseas buscar: ");
                respuesta = servicio.buscarLibroPorTitulo(scanner.nextLine());
                break;
            case 2:
                respuesta = servicio.listarLibros();
                break;
            case 3:
                respuesta = servicio.listarAutores();
                break;
            case 4:
                imprimirConSalto("Ingresa el año del que quieres buscar autores vivos: ");
                respuesta = servicio.listarAutoresVivosDeYear(scanner.nextLine());
                break;
            case 5:
                imprimirConSalto("Ingresa el código del idioma de los libros que deseas buscar: ");
                respuesta = servicio.listarLibrosPorIdioma(scanner.nextLine());
                break;
            case 0:
                respuesta = "¡Que tengas un buen día!";
                break;
            default:
                break;
        }
        imprimirConSalto(respuesta + "\n");
    }
}
