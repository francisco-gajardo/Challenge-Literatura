package com.ulises.biblioteca;

import com.ulises.biblioteca.model.Autor;
import com.ulises.biblioteca.model.Libro;
import com.ulises.biblioteca.repository.AutorRepository;
import com.ulises.biblioteca.repository.LibroRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Scanner;

@SpringBootApplication
public class BibliotecaApplication implements CommandLineRunner {

    private final AutorRepository autorRepository;
    private final LibroRepository libroRepository;

    public BibliotecaApplication(AutorRepository autorRepository, LibroRepository libroRepository) {
        this.autorRepository = autorRepository;
        this.libroRepository = libroRepository;
    }

    public static void main(String[] args) {
        SpringApplication.run(BibliotecaApplication.class, args);
    }

    @Override
    @Transactional(readOnly = true)
    public void run(String... args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;

        do {
            System.out.println();
            System.out.println("Elija la opcion a traves de su numero:");
            System.out.println("1.- buscar libro por titulo");
            System.out.println("2.- listar libros regsitrados");
            System.out.println("3.- listar autores resgistrados");
            System.out.println("4.- listar autores vivos en un determinado año");
            System.out.println("5.- listar libros por idioma");
            System.out.println("0.- salir");
            System.out.print("Opcion: ");

            while (!scanner.hasNextInt()) {
                System.out.print("Ingrese un numero valido: ");
                scanner.next();
            }
            opcion = scanner.nextInt();
            scanner.nextLine(); // limpiar

            switch (opcion) {
                case 1 -> buscarLibroPorTitulo(scanner);
                case 2 -> listarLibros();
                case 3 -> listarAutores();
                case 4 -> listarAutoresVivos(scanner);
                case 5 -> listarLibrosPorIdioma(scanner);
                case 0 -> System.out.println("Saliendo...");
                default -> System.out.println("Opcion no valida");
            }
        } while (opcion != 0);
    }

    private void buscarLibroPorTitulo(Scanner scanner) {
        System.out.print("Ingrese titulo (busqueda parcial, sin mayusculas): ");
        String titulo = scanner.nextLine().trim();
        List<Libro> libros = libroRepository.findByTituloContainingIgnoreCase(titulo);
        if (libros.isEmpty()) {
            System.out.println("No se encontraron libros con ese titulo.");
        } else {
            libros.forEach(l -> System.out.printf(" - %s | Autor: %s | Idioma: %s%n",
                    l.getTitulo(), l.getAutor().getNombre(), l.getIdioma()));
        }
    }

    private void listarLibros() {
        List<Libro> libros = libroRepository.findAll();
        if (libros.isEmpty()) {
            System.out.println("No hay libros registrados.");
        } else {
            libros.forEach(l -> System.out.printf(" - %s | Autor: %s | Idioma: %s%n",
                    l.getTitulo(), l.getAutor().getNombre(), l.getIdioma()));
        }
    }

    private void listarAutores() {
        List<Autor> autores = autorRepository.findAll();
        if (autores.isEmpty()) {
            System.out.println("No hay autores registrados.");
        } else {
            autores.forEach(a -> System.out.printf(" - %s (%d - %s)%n",
                    a.getNombre(), a.getAnioNacimiento(),
                    a.getAnioMuerte() != null ? a.getAnioMuerte().toString() : "vive"));
        }
    }

    private void listarAutoresVivos(Scanner scanner) {
        System.out.print("Ingrese año (ej. 1990): ");
        while (!scanner.hasNextInt()) {
            System.out.print("Ingrese un año valido: ");
            scanner.next();
        }
        int anio = scanner.nextInt();
        scanner.nextLine();
        List<Autor> autores = autorRepository.findAutoresVivosEnAnio(anio);
        if (autores.isEmpty()) {
            System.out.println("No se encontraron autores vivos en ese año.");
        } else {
            autores.forEach(a -> System.out.printf(" - %s (%d - %s)%n",
                    a.getNombre(), a.getAnioNacimiento(),
                    a.getAnioMuerte() != null ? a.getAnioMuerte().toString() : "vive"));
        }
    }

    private void listarLibrosPorIdioma(Scanner scanner) {
        System.out.print("Ingrese idioma (ej. es, en, fr): ");
        String idioma = scanner.nextLine().trim();
        List<Libro> libros = libroRepository.findByIdiomaIgnoreCase(idioma);
        if (libros.isEmpty()) {
            System.out.println("No se encontraron libros para ese idioma.");
        } else {
            libros.forEach(l -> System.out.printf(" - %s | Autor: %s | Idioma: %s%n",
                    l.getTitulo(), l.getAutor().getNombre(), l.getIdioma()));
        }
    }
}
