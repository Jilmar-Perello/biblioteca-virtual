package com.alura.library.principal;

import com.alura.library.model.Autor;
import com.alura.library.model.Libro;
import com.alura.library.model.LibroDTO;
import com.alura.library.model.LibroDTOResponse;
import com.alura.library.repository.AutorRepository;
import com.alura.library.repository.LibroRepository;
import com.alura.library.service.ConsumoAPI;
import com.alura.library.service.ConvierteDatos;

import java.util.List;
import java.util.Scanner;

public class Principal {
    private Scanner teclado = new Scanner(System.in);
    private ConsumoAPI consumoApi = new ConsumoAPI();
    private final String URL_BASE = "https://gutendex.com/books/";
    private ConvierteDatos conversor = new ConvierteDatos();
    private List<Libro> libros;
    private List<Autor> autores;

    private LibroRepository libroRepository;
    private AutorRepository autorRepository;

    public Principal(LibroRepository libroRepository, AutorRepository autorRepository) {
        this.libroRepository = libroRepository;
        this.autorRepository = autorRepository;
    }

    public void muestraElMenu(){
        var opcion = -1;
        while (opcion!=0){

            System.out.printf("""
                    Elija la opcion a travéz de su numero:
                    1. buscar libro por titulo
                    2. listar libros registrados
                    3. listar autores registrados
                    4. listar autores vivos en un determinado año
                    5. listar libros por idioma
                    0. salir
                    """);
            opcion = teclado.nextInt();
            teclado.nextLine();

            switch (opcion){
                case 1:
                    buscarLibro();
                    break;
                case 2:
                    showLibrosRegistrados();
                    break;
                case 3:
                    showListaDeAutores();
                    break;
                case 4:
                    listarAutoresVivosHasta();
                    break;
                case 5:
                    listarLibrosPorIdioma();
                    break;
                case 0:
                    System.out.println("Cerrando la aplicación...");
                    break;
                default:
                    System.out.println("Opcion no válida");
                    break;

            }
        }
    }

    private void listarLibrosPorIdioma() {
        System.out.println("Selecciona un idioma:");
        System.out.println("1 - Inglés (en)");
        System.out.println("2 - Español (es)");
        System.out.println("3 - Francés (fr)");
        System.out.println("4 - Alemán (de)");

        int opcion = teclado.nextInt();
        teclado.nextLine(); // limpiar buffer

        String idioma = switch (opcion) {
            case 1 -> "en";
            case 2 -> "es";
            case 3 -> "fr";
            case 4 -> "de";
            default -> {
                System.out.println("Opción inválida");
                yield null;
            }
        };

        if (idioma != null) {
            List<Libro> libros = libroRepository.findByIdioma(idioma);

            if (libros.isEmpty()) {
                System.out.println("No se encontraron libros en el idioma: " + idioma);
            } else {
                System.out.println("Libros en idioma " + idioma + ":");
                libros.forEach(l -> System.out.println(l));
            }
        }
    }


    private void listarAutoresVivosHasta() {
        System.out.println("Ingresa el año límite:");
        int anio = teclado.nextInt();
        teclado.nextLine(); // limpiar buffer

        List<Autor> autoresVivos = autorRepository.findAutoresVivosHasta(anio);

        if (autoresVivos.isEmpty()) {
            System.out.println("No se encontraron autores vivos hasta " + anio);
        } else {
            System.out.println("Autores vivos hasta " + anio + ":");
            autoresVivos.forEach(a -> {
                System.out.println("- " + a.getNombre() +
                        " (nacido: " + a.getBirthYear() +
                        (a.getDeathYear() != null ? ", murió: " + a.getDeathYear() : ", aún vivo") + ")");
            });
        }
    }


    private void showListaDeAutores() {
        autores = autorRepository.findAll();
        autores.stream().forEach(a -> System.out.println(a.toStringConLibros()));
    }

    private void showLibrosRegistrados() {
        libros = libroRepository.findAll();
        libros.stream().forEach(System.out::println);
    }

    private void buscarLibro() {
        LibroDTO datosLibro = getDatosLibro();

        if (datosLibro != null) {
            Libro libro = new Libro(datosLibro);
            System.out.println("Guardando libro: " + libro.getTitulo());
            libroRepository.save(libro);
            System.out.println("Libro guardado: " + datosLibro.titulo());
        }

    }

    private LibroDTO getDatosLibro() {
        System.out.println("Escribe el nombre del libro que deseas buscar");
        var nombreLibro = teclado.nextLine();

        // Consumir la API
        var json = consumoApi.obtenerDatos(URL_BASE + "?search=" + nombreLibro.replace(" ", "%20"));
        //System.out.println("JSON recibido: " + json);

        // Convertir el JSON a LibroDTOResponse
        LibroDTOResponse respuesta = conversor.obtenerDatos(json, LibroDTOResponse.class);

        // Validar que haya resultados
        if (respuesta.results() != null && !respuesta.results().isEmpty()) {
            return respuesta.results().get(0); // tomar el primer libro
        } else {
            System.out.println("No se encontraron libros con ese nombre.");
            return null;
        }

    }

}
