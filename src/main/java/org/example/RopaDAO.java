package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class RopaDAO {

    public void crearTabla() throws SQLException {
        String sql = "IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='ropa' AND xtype='U') " +
                     "CREATE TABLE ropa (" +
                     "id INT PRIMARY KEY IDENTITY(1,1), " +
                     "tipo VARCHAR(100) NOT NULL, " +
                     "marca VARCHAR(100) NOT NULL, " +
                     "talla VARCHAR(10), " +
                     "color VARCHAR(50), " +
                     "precio DECIMAL(10,2))";

        try (Connection conn = ConfiguracionDB.obtenerConexion();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    public void crear(Ropa ropa) throws SQLException {
        String sql = "INSERT INTO ropa (tipo, marca, talla, color, precio) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = ConfiguracionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, ropa.getTipo());
            pstmt.setString(2, ropa.getMarca());
            pstmt.setString(3, ropa.getTalla());
            pstmt.setString(4, ropa.getColor());
            pstmt.setDouble(5, ropa.getPrecio());
            pstmt.executeUpdate();
            System.out.println("✓ Prenda agregada exitosamente");
        }
    }

    public List<Ropa> listarTodos() throws SQLException {
        List<Ropa> lista = new ArrayList<>();
        String sql = "SELECT * FROM ropa ORDER BY id";

        try (Connection conn = ConfiguracionDB.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Ropa ropa = new Ropa(
                        rs.getInt("id"),
                        rs.getString("tipo"),
                        rs.getString("marca"),
                        rs.getString("talla"),
                        rs.getString("color"),
                        rs.getDouble("precio")
                );
                lista.add(ropa);
            }
        }
        return lista;
    }

    public Ropa buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM ropa WHERE id = ?";

        try (Connection conn = ConfiguracionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Ropa(
                            rs.getInt("id"),
                            rs.getString("tipo"),
                            rs.getString("marca"),
                            rs.getString("talla"),
                            rs.getString("color"),
                            rs.getDouble("precio")
                    );
                }
            }
        }
        return null;
    }

    public void actualizar(Ropa ropa) throws SQLException {
        String sql = "UPDATE ropa SET tipo = ?, marca = ?, talla = ?, color = ?, precio = ? WHERE id = ?";

        try (Connection conn = ConfiguracionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, ropa.getTipo());
            pstmt.setString(2, ropa.getMarca());
            pstmt.setString(3, ropa.getTalla());
            pstmt.setString(4, ropa.getColor());
            pstmt.setDouble(5, ropa.getPrecio());
            pstmt.setInt(6, ropa.getId());

            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("✓ Prenda actualizada exitosamente");
            } else {
                System.out.println("✗ No se encontró la prenda con ID: " + ropa.getId());
            }
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM ropa WHERE id = ?";

        try (Connection conn = ConfiguracionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);

            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("✓ Prenda eliminada exitosamente");
            } else {
                System.out.println("✗ No se encontró la prenda con ID: " + id);
            }
        }
    }
}

