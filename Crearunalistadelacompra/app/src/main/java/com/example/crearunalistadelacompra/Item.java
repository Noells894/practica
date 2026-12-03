package com.example.crearunalistadelacompra;

public class Item{
    private String nombre;
    private String cantidad;
    private int imagenId;

    public Item(String nombre, String cantidad, int imagenId) {
        this.nombre = nombre;
        this.cantidad = cantidad;
        this.imagenId = imagenId;
    }

    public String getNombre() {
        return nombre;
    }

    public String getCantidad() {
        return cantidad;
    }

    public int getImagenId() {
        return imagenId;
    }
}