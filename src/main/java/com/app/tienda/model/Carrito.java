package com.app.tienda.model;

import jakarta.persistence.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Carrito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDate fechaCreacion;

    @Transient // 👈 IMPORTANTE (no lo guarda en DB todavía)
    private List<Producto> productos;

    public Carrito() {
        this.fechaCreacion = LocalDate.now();
        this.productos = new ArrayList<>();
    }

    public Long getId() {
        return id;
    }

    public LocalDate getFechaCreacion() {
        return fechaCreacion;
    }

    public List<Producto> getProductos() {
        return productos;
    }

    public void agregarProducto(Producto nuevo) {

        for (Producto p : productos) {
            if (p.getNombre().equals(nuevo.getNombre())) {
                p.setCantidad(p.getCantidad() + 1);
                return;
            }
        }

        nuevo.setCantidad(1);
        productos.add(nuevo);
    }

    public double calcularTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.calcularTotal();
        }
        return total;
    }

    public int getCantidadProductos() {
        int total = 0;
        for (Producto p : productos) {
            total += p.getCantidad();
        }
        return total;
    }
}