package org.example;

public class Musica {
    private int id;
    private String titulo;
    private String artista;
    private String album;
    private int anio;

    public Musica() {
    }

    public Musica(int id, String titulo, String artista, String album, int anio) {
        this.id = id;
        this.titulo = titulo;
        this.artista = artista;
        this.album = album;
        this.anio = anio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getArtista() {
        return artista;
    }

    public void setArtista(String artista) {
        this.artista = artista;
    }

    public String getAlbum() {
        return album;
    }

    public void setAlbum(String album) {
        this.album = album;
    }

    public int getAnio() {
        return anio;
    }

    public void setAnio(int anio) {
        this.anio = anio;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Título: %s | Artista: %s | Álbum: %s | Año: %d",
                id, titulo, artista, album, anio);
    }
}

