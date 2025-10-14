package org.example;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static MusicaDAO musicaDAO = new MusicaDAO();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            musicaDAO.crearTabla();
            mostrarMenu();
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos: " + e.getMessage());
        }
    }

    private static void mostrarMenu() {
        while (true) {
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║    SISTEMA DE GESTIÓN DE MÚSICA    ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.println("1. Agregar canción");
            System.out.println("2. Listar todas las canciones");
            System.out.println("3. Buscar canción por ID");
            System.out.println("4. Actualizar canción");
            System.out.println("5. Eliminar canción");
            System.out.println("6. Salir");
            System.out.print("\nSeleccione una opción: ");

            int opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1:
                        agregarCancion();
                        break;
                    case 2:
                        listarCanciones();
                        break;
                    case 3:
                        buscarCancion();
                        break;
                    case 4:
                        actualizarCancion();
                        break;
                    case 5:
                        eliminarCancion();
                        break;
                    case 6:
                        System.out.println("\n¡Hasta pronto!");
                        return;
                    default:
                        System.out.println("Opción no válida");
                }
            } catch (SQLException e) {
                System.out.println("Error: " + e.getMessage());
            }
        }
    }

    private static void agregarCancion() throws SQLException {
        System.out.println("\n--- AGREGAR CANCIÓN ---");
        System.out.print("Título: ");
        String titulo = scanner.nextLine();
        System.out.print("Artista: ");
        String artista = scanner.nextLine();
        System.out.print("Álbum: ");
        String album = scanner.nextLine();
        System.out.print("Año: ");
        int anio = leerEntero();

        Musica musica = new Musica();
        musica.setTitulo(titulo);
        musica.setArtista(artista);
        musica.setAlbum(album);
        musica.setAnio(anio);

        musicaDAO.crear(musica);
    }

    private static void listarCanciones() throws SQLException {
        System.out.println("\n--- LISTA DE CANCIONES ---");
        List<Musica> lista = musicaDAO.listarTodos();

        if (lista.isEmpty()) {
            System.out.println("No hay canciones registradas");
        } else {
            for (Musica m : lista) {
                System.out.println(m);
            }
            System.out.println("\nTotal: " + lista.size() + " canción(es)");
        }
    }

    private static void buscarCancion() throws SQLException {
        System.out.println("\n--- BUSCAR CANCIÓN ---");
        System.out.print("Ingrese el ID: ");
        int id = leerEntero();

        Musica musica = musicaDAO.buscarPorId(id);
        if (musica != null) {
            System.out.println("\n" + musica);
        } else {
            System.out.println("No se encontró canción con ID: " + id);
        }
    }

    private static void actualizarCancion() throws SQLException {
        System.out.println("\n--- ACTUALIZAR CANCIÓN ---");
        System.out.print("Ingrese el ID de la canción a actualizar: ");
        int id = leerEntero();

        Musica musica = musicaDAO.buscarPorId(id);
        if (musica == null) {
            System.out.println("No se encontró canción con ID: " + id);
            return;
        }

        System.out.println("Canción actual: " + musica);
        System.out.println("\nIngrese los nuevos datos (presione Enter para mantener el valor actual):");

        System.out.print("Título [" + musica.getTitulo() + "]: ");
        String titulo = scanner.nextLine();
        if (!titulo.isEmpty()) musica.setTitulo(titulo);

        System.out.print("Artista [" + musica.getArtista() + "]: ");
        String artista = scanner.nextLine();
        if (!artista.isEmpty()) musica.setArtista(artista);

        System.out.print("Álbum [" + musica.getAlbum() + "]: ");
        String album = scanner.nextLine();
        if (!album.isEmpty()) musica.setAlbum(album);

        System.out.print("Año [" + musica.getAnio() + "]: ");
        String anioStr = scanner.nextLine();
        if (!anioStr.isEmpty()) musica.setAnio(Integer.parseInt(anioStr));

        musicaDAO.actualizar(musica);
    }

    private static void eliminarCancion() throws SQLException {
        System.out.println("\n--- ELIMINAR CANCIÓN ---");
        System.out.print("Ingrese el ID de la canción a eliminar: ");
        int id = leerEntero();

        Musica musica = musicaDAO.buscarPorId(id);
        if (musica != null) {
            System.out.println("\n" + musica);
            System.out.print("¿Está seguro de eliminar esta canción? (S/N): ");
            String confirmacion = scanner.nextLine();
            if (confirmacion.equalsIgnoreCase("S")) {
                musicaDAO.eliminar(id);
            } else {
                System.out.println("Operación cancelada");
            }
        } else {
            System.out.println("No se encontró canción con ID: " + id);
        }
    }

    private static int leerEntero() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Por favor ingrese un número válido: ");
            }
        }
    }
}
