package com.app.tienda.model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;

public class Carrito {

    private ArrayList<Producto> productos;
    private boolean completado;
    private String fechaCompletado;

    public Carrito() {
        this.productos = new ArrayList<>();
        this.completado = false;
        this.fechaCompletado = null;
    }

    // Constructor de copia (para duplicar un carrito viejo)
    public Carrito(Carrito original) {
        this.productos = new ArrayList<>();
        this.completado = false;
        this.fechaCompletado = null;

        for (Producto p : original.getProductos()) {
            this.productos.add(new Producto(
                p.getNombre(),
                p.getPrecio(),
                p.getCantidad(),
                p.getTienda(),
                p.getIcono()   // <-- faltaba este
            ));
        }
    }

    public void completar() {
        this.completado = true;
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        this.fechaCompletado = LocalDateTime.now().format(formato);
    }

    public void agregarProducto(Producto productoNuevo) {

        for (Producto p : productos) {

            if (p.getNombre().equals(productoNuevo.getNombre())
                    && p.getTienda() == productoNuevo.getTienda()) {

                p.setCantidad(p.getCantidad() + 1);
                return;
            }
        }

        Producto copia = new Producto(
                productoNuevo.getNombre(),
                productoNuevo.getPrecio(),
                1,
                productoNuevo.getTienda(),
                productoNuevo.getIcono()   // <-- faltaba este
        );

        productos.add(copia);
    }

    public void eliminarProducto(Producto producto) {
        productos.remove(producto);
    }

    public double calcularTotal() {

        double total = 0;

        for (Producto p : productos) {
            total += p.calcularTotal();
        }

        return total;
    }

    public void vaciarCarrito() {
        productos.clear();
    }

    public ArrayList<Producto> getProductos() {
        return productos;
    }

    public int getCantidadProductos() {

        int total = 0;

        for (Producto p : productos) {
            total += p.getCantidad();
        }

        return total;
    }

    public boolean isCompletado() {
        return completado;
    }

    public String getFechaCompletado() {
        return fechaCompletado;
    }

}