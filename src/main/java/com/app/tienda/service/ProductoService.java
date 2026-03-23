package com.app.tienda.service;

import com.app.tienda.model.*;

import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class ProductoService {

    // Catálogo en memoria: se inicializa una vez al arrancar la app
    private final Map<Tienda, List<Producto>> catalogo = new LinkedHashMap<>();

    public ProductoService() {
        inicializarCatalogo();
    }

    private void inicializarCatalogo() {

        List<Producto> carlitos = new ArrayList<>();
        carlitos.add(new Producto("Banana",        250, 1, Tienda.CARLITOS, "banana"));
        carlitos.add(new Producto("Papa",          120, 1, Tienda.CARLITOS, "leaf"));
        carlitos.add(new Producto("Boniato",       300, 1, Tienda.CARLITOS, "leaf"));
        carlitos.add(new Producto("Huevos",        300, 1, Tienda.CARLITOS, "egg"));
        carlitos.add(new Producto("Sandía",        300, 1, Tienda.CARLITOS, "melon"));
        carlitos.add(new Producto("Melón",         300, 1, Tienda.CARLITOS, "melon"));
        carlitos.add(new Producto("Cebolla",       300, 1, Tienda.CARLITOS, "leaf"));
        carlitos.add(new Producto("Tomate",        300, 1, Tienda.CARLITOS, "circle"));
        carlitos.add(new Producto("Tomate cherry", 300, 1, Tienda.CARLITOS, "circle"));
        carlitos.add(new Producto("Lechuga",       300, 1, Tienda.CARLITOS, "leaf"));
        carlitos.add(new Producto("Ajo",           300, 1, Tienda.CARLITOS, "leaf"));
        carlitos.add(new Producto("Uvas",          300, 1, Tienda.CARLITOS, "grape"));
        catalogo.put(Tienda.CARLITOS, carlitos);

        List<Producto> colonial = new ArrayList<>();
        colonial.add(new Producto("Queso",             80,  1, Tienda.COLONIAL, "cheese"));
        colonial.add(new Producto("Jamón",             150, 1, Tienda.COLONIAL, "beef"));
        colonial.add(new Producto("Rapiditas",         90,  1, Tienda.COLONIAL, "package"));
        colonial.add(new Producto("Yogurt light",      90,  1, Tienda.COLONIAL, "cup-soda"));
        colonial.add(new Producto("Casancream",        90,  1, Tienda.COLONIAL, "package"));
        colonial.add(new Producto("Leche",             90,  1, Tienda.COLONIAL, "milk"));
        colonial.add(new Producto("Arroz",             90,  1, Tienda.COLONIAL, "package"));
        colonial.add(new Producto("Fideos",            90,  1, Tienda.COLONIAL, "package"));
        colonial.add(new Producto("Harina",            90,  1, Tienda.COLONIAL, "package"));
        colonial.add(new Producto("Galletas de Arroz", 90,  1, Tienda.COLONIAL, "cookie"));
        colonial.add(new Producto("Aceite",            90,  1, Tienda.COLONIAL, "droplet"));
        colonial.add(new Producto("Sal",               90,  1, Tienda.COLONIAL, "package"));
        colonial.add(new Producto("Azúcar",            90,  1, Tienda.COLONIAL, "package"));
        catalogo.put(Tienda.COLONIAL, colonial);

        List<Producto> frosty = new ArrayList<>();
        frosty.add(new Producto("Carne picada especial", 180, 1, Tienda.FROSTY, "beef"));
        frosty.add(new Producto("Aguja",                 280, 1, Tienda.FROSTY, "beef"));
        frosty.add(new Producto("Bondiola",              280, 1, Tienda.FROSTY, "beef"));
        frosty.add(new Producto("Pescado",               280, 1, Tienda.FROSTY, "fish"));
        frosty.add(new Producto("Nuggets",               280, 1, Tienda.FROSTY, "beef"));
        frosty.add(new Producto("Kamikama",              280, 1, Tienda.FROSTY, "fish"));
        frosty.add(new Producto("Contramuslo",           280, 1, Tienda.FROSTY, "drumstick"));
        frosty.add(new Producto("Milanesa carne",        280, 1, Tienda.FROSTY, "beef"));
        catalogo.put(Tienda.FROSTY, frosty);

        List<Producto> veterinaria = new ArrayList<>();
        veterinaria.add(new Producto("Arena gatos", 450, 1, Tienda.VETERINARIA, "cat"));
        catalogo.put(Tienda.VETERINARIA, veterinaria);

        List<Producto> carniceria = new ArrayList<>();
        carniceria.add(new Producto("Pechuga",        600, 1, Tienda.CARNICERIA, "drumstick"));
        carniceria.add(new Producto("Milanesa pollo", 350, 1, Tienda.CARNICERIA, "drumstick"));
        catalogo.put(Tienda.CARNICERIA, carniceria);
    }

    public List<Producto> obtenerProductos(Tienda tienda) {
        return catalogo.getOrDefault(tienda, new ArrayList<>());
    }

    public void agregarProducto(Tienda tienda, Producto producto) {
        catalogo.computeIfAbsent(tienda, k -> new ArrayList<>()).add(producto);
    }

    public void eliminarProductoCatalogo(Tienda tienda, String nombre) {
        List<Producto> productos = catalogo.get(tienda);
        if (productos != null) {
            productos.removeIf(p -> p.getNombre().equals(nombre));
        }
    }

}