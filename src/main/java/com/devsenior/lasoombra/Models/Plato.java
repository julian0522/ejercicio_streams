package com.devsenior.lasoombra.Models;

public class Plato {
     private String nombre;
    private double precio;
    private int calorias;
    private Categoria categoria;
    private Stand stand;

    public Plato(String nombre, double precio, int calorias, Categoria categoria, Stand stand) {
        this.nombre = nombre;
        this.precio = precio;
        this.calorias = calorias;
        this.categoria = categoria;
        this.stand = stand;
    }

    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCalorias() {
        return calorias;
    }

    public Categoria getCategoria() {
        return categoria;
    }

    public Stand getStand() {
        return stand;
    }

    @Override
    public String toString() {
        return String.format("%-15s | Precio: $%.2f COP | Calorías: %d | Categoría: %s | Stand: %s",
                nombre, precio, calorias, categoria, stand.getNombre());
    }
}
