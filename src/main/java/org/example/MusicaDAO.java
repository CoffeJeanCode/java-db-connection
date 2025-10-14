package org.example;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MusicaDAO {

    public void crearTabla() throws SQLException {
        String sql = "IF NOT EXISTS (SELECT * FROM sysobjects WHERE name='musica' AND xtype='U') " +
                     "CREATE TABLE musica (" +
                     "id INT PRIMARY KEY IDENTITY(1,1), " +
                     "titulo VARCHAR(200) NOT NULL, " +
                     "artista VARCHAR(200) NOT NULL, " +
                     "album VARCHAR(200), " +
                     "anio INT)";

        try (Connection conn = ConfiguracionDB.obtenerConexion();
             Statement stmt = conn.createStatement()) {
            stmt.execute(sql);
        }
    }

    public void crear(Musica musica) throws SQLException {
        String sql = "INSERT INTO musica (titulo, artista, album, anio) VALUES (?, ?, ?, ?)";

        try (Connection conn = ConfiguracionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, musica.getTitulo());
            pstmt.setString(2, musica.getArtista());
            pstmt.setString(3, musica.getAlbum());
            pstmt.setInt(4, musica.getAnio());
            pstmt.executeUpdate();
            System.out.println("✓ Canción agregada exitosamente");
        }
    }

    public List<Musica> listarTodos() throws SQLException {
        List<Musica> lista = new ArrayList<>();
        String sql = "SELECT * FROM musica ORDER BY id";

        try (Connection conn = ConfiguracionDB.obtenerConexion();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Musica musica = new Musica(
                        rs.getInt("id"),
                        rs.getString("titulo"),
                        rs.getString("artista"),
                        rs.getString("album"),
                        rs.getInt("anio")
                );
                lista.add(musica);
            }
        }
        return lista;
    }

    public Musica buscarPorId(int id) throws SQLException {
        String sql = "SELECT * FROM musica WHERE id = ?";

        try (Connection conn = ConfiguracionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);

            try (ResultSet rs = pstmt.executeQuery()) {
                if (rs.next()) {
                    return new Musica(
                            rs.getInt("id"),
                            rs.getString("titulo"),
                            rs.getString("artista"),
                            rs.getString("album"),
                            rs.getInt("anio")
                    );
                }
            }
        }
        return null;
    }

    public void actualizar(Musica musica) throws SQLException {
        String sql = "UPDATE musica SET titulo = ?, artista = ?, album = ?, anio = ? WHERE id = ?";

        try (Connection conn = ConfiguracionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, musica.getTitulo());
            pstmt.setString(2, musica.getArtista());
            pstmt.setString(3, musica.getAlbum());
            pstmt.setInt(4, musica.getAnio());
            pstmt.setInt(5, musica.getId());

            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("✓ Canción actualizada exitosamente");
            } else {
                System.out.println("✗ No se encontró la canción con ID: " + musica.getId());
            }
        }
    }

    public void eliminar(int id) throws SQLException {
        String sql = "DELETE FROM musica WHERE id = ?";

        try (Connection conn = ConfiguracionDB.obtenerConexion();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, id);

            int filas = pstmt.executeUpdate();
            if (filas > 0) {
                System.out.println("✓ Canción eliminada exitosamente");
            } else {
                System.out.println("✗ No se encontró la canción con ID: " + id);
            }
        }
    }
}

