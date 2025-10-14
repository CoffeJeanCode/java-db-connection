package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class ConfiguracionDB {
    private static final String URL = "jdbc:sqlserver://localhost:1433;databaseName=master;encrypt=false;trustServerCertificate=true;";
    private static final String USER = "sa";
    private static final String PASSWORD = "Password12345!";
    private static final int MAX_REINTENTOS = 3;
    private static final int TIEMPO_ESPERA = 2000; // 2 segundos

    public static Connection obtenerConexion() throws SQLException {
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se encontró el driver de SQL Server", e);
        }

        SQLException ultimoError = null;
        
        for (int intento = 1; intento <= MAX_REINTENTOS; intento++) {
            try {
                System.out.println("Intentando conectar a la base de datos... (intento " + intento + "/" + MAX_REINTENTOS + ")");
                Connection conn = DriverManager.getConnection(URL, USER, PASSWORD);
                System.out.println("✓ Conexión establecida correctamente");
                return conn;
            } catch (SQLException e) {
                ultimoError = e;
                if (intento < MAX_REINTENTOS) {
                    System.out.println("✗ Error al conectar. Reintentando en " + (TIEMPO_ESPERA/1000) + " segundos...");
                    try {
                        Thread.sleep(TIEMPO_ESPERA);
                    } catch (InterruptedException ie) {
                        Thread.currentThread().interrupt();
                        throw new SQLException("Conexión interrumpida", ie);
                    }
                }
            }
        }
        
        throw new SQLException("No se pudo establecer conexión después de " + MAX_REINTENTOS + " intentos. "
                + "Verifica que el contenedor esté corriendo y la contraseña sea correcta: " + ultimoError.getMessage(), ultimoError);
    }

    public static void closeConnection(Connection connection) throws SQLException {
        if (connection != null && !connection.isClosed()) {
            connection.close();
        }
    }

    public static boolean probarConexion() {
        try (Connection conn = obtenerConexion()) {
            return conn != null && !conn.isClosed();
        } catch (SQLException e) {
            System.out.println("Error en prueba de conexión: " + e.getMessage());
            return false;
        }
    }
}
