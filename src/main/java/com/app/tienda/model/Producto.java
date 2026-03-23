package com.app.tienda.model;

public class Producto {

    private String nombre;
    private double precio;
    private int cantidad;
    private Tienda tienda;
    private String icono;

    // Constructor original: recibe ícono explícito
    public Producto(String nombre, double precio, int cantidad, Tienda tienda, String icono) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        this.tienda = tienda;
        this.icono = icono;
    }

    public String getNombre() { return nombre; }
    public double getPrecio() { return precio; }
    public int getCantidad() { return cantidad; }
    public Tienda getTienda() { return tienda; }
    public String getIcono() { return icono; }

    public void setNombre(String nombre) { this.nombre = nombre; }
    public void setPrecio(double precio) { this.precio = precio; }
    public void setCantidad(int cantidad) { this.cantidad = cantidad; }
    public void setTienda(Tienda tienda) { this.tienda = tienda; }

    public double calcularTotal() {
        return precio * cantidad;
    }

}