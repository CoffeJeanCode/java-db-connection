package org.example;

public class Ropa {
    private int id;
    private String tipo;
    private String marca;
    private String talla;
    private String color;
    private double precio;

    public Ropa() {
    }

    public Ropa(int id, String tipo, String marca, String talla, String color, double precio) {
        this.id = id;
        this.tipo = tipo;
        this.marca = marca;
        this.talla = talla;
        this.color = color;
        this.precio = precio;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public double getPrecio() {
        return precio;
    }

    public void setPrecio(double precio) {
        this.precio = precio;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | Tipo: %s | Marca: %s | Talla: %s | Color: %s | Precio: $%.2f",
                id, tipo, marca, talla, color, precio);
    }
}

