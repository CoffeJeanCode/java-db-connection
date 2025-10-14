package org.example;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static RopaDAO ropaDAO = new RopaDAO();
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        try {
            ropaDAO.crearTabla();
            mostrarMenu();
        } catch (SQLException e) {
            System.out.println("Error al conectar con la base de datos: " + e.getMessage());
        }
    }

    private static void mostrarMenu() {
        while (true) {
            System.out.println("\n╔════════════════════════════════════╗");
            System.out.println("║    SISTEMA DE GESTIÓN DE ROPA      ║");
            System.out.println("╚════════════════════════════════════╝");
            System.out.println("1. Agregar prenda");
            System.out.println("2. Listar todas las prendas");
            System.out.println("3. Buscar prenda por ID");
            System.out.println("4. Actualizar prenda");
            System.out.println("5. Eliminar prenda");
            System.out.println("6. Salir");
            System.out.print("\nSeleccione una opción: ");

            int opcion = leerEntero();

            try {
                switch (opcion) {
                    case 1:
                        agregarPrenda();
                        break;
                    case 2:
                        listarPrendas();
                        break;
                    case 3:
                        buscarPrenda();
                        break;
                    case 4:
                        actualizarPrenda();
                        break;
                    case 5:
                        eliminarPrenda();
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

    private static void agregarPrenda() throws SQLException {
        System.out.println("\n--- AGREGAR PRENDA ---");
        System.out.print("Tipo (ej: Camisa, Pantalón, Vestido): ");
        String tipo = scanner.nextLine();
        System.out.print("Marca: ");
        String marca = scanner.nextLine();
        System.out.print("Talla (ej: S, M, L, XL): ");
        String talla = scanner.nextLine();
        System.out.print("Color: ");
        String color = scanner.nextLine();
        System.out.print("Precio: $");
        double precio = leerDecimal();

        Ropa ropa = new Ropa();
        ropa.setTipo(tipo);
        ropa.setMarca(marca);
        ropa.setTalla(talla);
        ropa.setColor(color);
        ropa.setPrecio(precio);

        ropaDAO.crear(ropa);
    }

    private static void listarPrendas() throws SQLException {
        System.out.println("\n--- LISTA DE PRENDAS ---");
        List<Ropa> lista = ropaDAO.listarTodos();

        if (lista.isEmpty()) {
            System.out.println("No hay prendas registradas");
        } else {
            for (Ropa r : lista) {
                System.out.println(r);
            }
            System.out.println("\nTotal: " + lista.size() + " prenda(s)");
        }
    }

    private static void buscarPrenda() throws SQLException {
        System.out.println("\n--- BUSCAR PRENDA ---");
        System.out.print("Ingrese el ID: ");
        int id = leerEntero();

        Ropa ropa = ropaDAO.buscarPorId(id);
        if (ropa != null) {
            System.out.println("\n" + ropa);
        } else {
            System.out.println("No se encontró prenda con ID: " + id);
        }
    }

    private static void actualizarPrenda() throws SQLException {
        System.out.println("\n--- ACTUALIZAR PRENDA ---");
        System.out.print("Ingrese el ID de la prenda a actualizar: ");
        int id = leerEntero();

        Ropa ropa = ropaDAO.buscarPorId(id);
        if (ropa == null) {
            System.out.println("No se encontró prenda con ID: " + id);
            return;
        }

        System.out.println("Prenda actual: " + ropa);
        System.out.println("\nIngrese los nuevos datos (presione Enter para mantener el valor actual):");

        System.out.print("Tipo [" + ropa.getTipo() + "]: ");
        String tipo = scanner.nextLine();
        if (!tipo.isEmpty()) ropa.setTipo(tipo);

        System.out.print("Marca [" + ropa.getMarca() + "]: ");
        String marca = scanner.nextLine();
        if (!marca.isEmpty()) ropa.setMarca(marca);

        System.out.print("Talla [" + ropa.getTalla() + "]: ");
        String talla = scanner.nextLine();
        if (!talla.isEmpty()) ropa.setTalla(talla);

        System.out.print("Color [" + ropa.getColor() + "]: ");
        String color = scanner.nextLine();
        if (!color.isEmpty()) ropa.setColor(color);

        System.out.print("Precio [" + ropa.getPrecio() + "]: $");
        String precioStr = scanner.nextLine();
        if (!precioStr.isEmpty()) ropa.setPrecio(Double.parseDouble(precioStr));

        ropaDAO.actualizar(ropa);
    }

    private static void eliminarPrenda() throws SQLException {
        System.out.println("\n--- ELIMINAR PRENDA ---");
        System.out.print("Ingrese el ID de la prenda a eliminar: ");
        int id = leerEntero();

        Ropa ropa = ropaDAO.buscarPorId(id);
        if (ropa != null) {
            System.out.println("\n" + ropa);
            System.out.print("¿Está seguro de eliminar esta prenda? (S/N): ");
            String confirmacion = scanner.nextLine();
            if (confirmacion.equalsIgnoreCase("S")) {
                ropaDAO.eliminar(id);
            } else {
                System.out.println("Operación cancelada");
            }
        } else {
            System.out.println("No se encontró prenda con ID: " + id);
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

    private static double leerDecimal() {
        while (true) {
            try {
                String input = scanner.nextLine();
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Por favor ingrese un precio válido: $");
            }
        }
    }
}
