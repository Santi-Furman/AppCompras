package com.app.tienda.controller;

import com.app.tienda.model.*;
import com.app.tienda.service.ProductoService;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

import java.util.ArrayList;

@Controller
public class TiendaController {

    private final ProductoService productoService;

    public TiendaController(ProductoService productoService) {
        this.productoService = productoService;
    }

    // ─── HOME ────────────────────────────────────────────────────────────────

    @GetMapping("/")
    public String home(Model model, HttpSession session) {

        ArrayList<Carrito> carritos = obtenerCarritos(session);
        ArrayList<Carrito> historial = obtenerHistorial(session);
        Integer carritoActual = (Integer) session.getAttribute("carritoActual");

        Carrito carrito = null;
        if (carritoActual != null && carritoActual < carritos.size()) {
            carrito = carritos.get(carritoActual);
        }

        model.addAttribute("carritos", carritos);
        model.addAttribute("historial", historial);
        model.addAttribute("carrito", carrito);
        model.addAttribute("carritoActual", carritoActual);
        model.addAttribute("tiendas", Tienda.values());

        return "index";
    }

    // ─── CREAR CARRITO ───────────────────────────────────────────────────────

    @PostMapping("/crear-carrito")
    public String crearCarrito(HttpSession session) {

        ArrayList<Carrito> carritos = obtenerCarritos(session);
        carritos.add(new Carrito());
        session.setAttribute("carritos", carritos);
        session.setAttribute("carritoActual", carritos.size() - 1);

        return "redirect:/";
    }

    // ─── SELECCIONAR CARRITO ACTIVO ──────────────────────────────────────────

    @PostMapping("/seleccionar-carrito")
    public String seleccionarCarrito(@RequestParam int indice, HttpSession session) {

        ArrayList<Carrito> carritos = obtenerCarritos(session);
        if (indice >= 0 && indice < carritos.size()) {
            session.setAttribute("carritoActual", indice);
        }

        return "redirect:/";
    }

    // ─── COMPLETAR CARRITO ───────────────────────────────────────────────────

    @PostMapping("/completar-carrito")
    public String completarCarrito(@RequestParam int indice, HttpSession session) {

        ArrayList<Carrito> carritos = obtenerCarritos(session);
        ArrayList<Carrito> historial = obtenerHistorial(session);

        if (indice < 0 || indice >= carritos.size()) return "redirect:/";

        Carrito carrito = carritos.get(indice);
        carrito.completar();
        historial.add(carrito);
        carritos.remove(indice);

        session.setAttribute("historial", historial);
        session.setAttribute("carritos", carritos);

        if (carritos.isEmpty()) {
            session.setAttribute("carritoActual", null);
        } else {
            session.setAttribute("carritoActual", Math.max(0, indice - 1));
        }

        return "redirect:/";
    }

    // ─── COPIAR CARRITO DEL HISTORIAL ────────────────────────────────────────

    @PostMapping("/copiar-carrito")
    public String copiarCarrito(@RequestParam int indice, HttpSession session) {

        ArrayList<Carrito> historial = obtenerHistorial(session);
        ArrayList<Carrito> carritos = obtenerCarritos(session);

        if (indice < 0 || indice >= historial.size()) return "redirect:/";

        carritos.add(new Carrito(historial.get(indice)));
        session.setAttribute("carritos", carritos);
        session.setAttribute("carritoActual", carritos.size() - 1);

        return "redirect:/";
    }

    // ─── VER TIENDA ──────────────────────────────────────────────────────────

    @GetMapping("/tienda/{nombre}")
    public String tienda(@PathVariable String nombre, Model model, HttpSession session) {

        Tienda tienda;
        try {
            tienda = Tienda.valueOf(nombre);
        } catch (IllegalArgumentException e) {
            return "redirect:/";
        }

        ArrayList<Carrito> carritos = obtenerCarritos(session);
        Integer carritoActual = (Integer) session.getAttribute("carritoActual");

        Carrito carrito = null;
        if (carritoActual != null && carritoActual < carritos.size()) {
            carrito = carritos.get(carritoActual);
        }

        model.addAttribute("productos", productoService.obtenerProductos(tienda));
        model.addAttribute("tienda", tienda);
        model.addAttribute("carrito", carrito);
        model.addAttribute("iconos", iconosDisponibles());

        return "tienda";
    }

    // ─── AGREGAR AL CARRITO ──────────────────────────────────────────────────

    @PostMapping("/agregar")
    public String agregarProducto(
            @RequestParam String nombre,
            @RequestParam String tienda,
            HttpSession session) {

        ArrayList<Carrito> carritos = obtenerCarritos(session);
        Integer carritoActual = (Integer) session.getAttribute("carritoActual");

        if (carritoActual == null || carritoActual >= carritos.size()) return "redirect:/";

        Tienda tiendaEnum;
        try {
            tiendaEnum = Tienda.valueOf(tienda);
        } catch (IllegalArgumentException e) {
            return "redirect:/";
        }

        Carrito carrito = carritos.get(carritoActual);

        Producto producto = productoService.obtenerProductos(tiendaEnum)
                .stream()
                .filter(p -> p.getNombre().equals(nombre))
                .findFirst()
                .orElse(null);

        if (producto != null) carrito.agregarProducto(producto);

        return "redirect:/tienda/" + tienda;
    }

    // ─── ELIMINAR DEL CARRITO ────────────────────────────────────────────────

    @PostMapping("/eliminar")
    public String eliminarProducto(
            @RequestParam String nombre,
            @RequestParam String tienda,
            HttpSession session) {

        ArrayList<Carrito> carritos = obtenerCarritos(session);
        Integer carritoActual = (Integer) session.getAttribute("carritoActual");

        if (carritoActual == null || carritoActual >= carritos.size()) return "redirect:/";

        carritos.get(carritoActual).getProductos()
                .removeIf(p -> p.getNombre().equals(nombre) && p.getTienda().name().equals(tienda));

        return "redirect:/tienda/" + tienda;
    }

    // ─── VACIAR CARRITO ──────────────────────────────────────────────────────

    @PostMapping("/vaciar-carrito")
    public String vaciarCarrito(HttpSession session) {

        ArrayList<Carrito> carritos = obtenerCarritos(session);
        Integer carritoActual = (Integer) session.getAttribute("carritoActual");

        if (carritoActual != null && carritoActual < carritos.size()) {
            carritos.get(carritoActual).vaciarCarrito();
        }

        return "redirect:/";
    }

    // ─── AGREGAR PRODUCTO AL CATÁLOGO ────────────────────────────────────────

    @PostMapping("/catalogo/agregar")
    public String agregarProductoCatalogo(
            @RequestParam String nombre,
            @RequestParam double precio,
            @RequestParam String icono,
            @RequestParam String tienda) {

        Tienda tiendaEnum;
        try {
            tiendaEnum = Tienda.valueOf(tienda);
        } catch (IllegalArgumentException e) {
            return "redirect:/";
        }

        Producto nuevo = new Producto(nombre.trim(), precio, 1, tiendaEnum, icono);
        productoService.agregarProducto(tiendaEnum, nuevo);

        return "redirect:/tienda/" + tienda;
    }

    // ─── ELIMINAR PRODUCTO DEL CATÁLOGO ─────────────────────────────────────

    @PostMapping("/catalogo/eliminar")
    public String eliminarProductoCatalogo(
            @RequestParam String nombre,
            @RequestParam String tienda) {

        Tienda tiendaEnum;
        try {
            tiendaEnum = Tienda.valueOf(tienda);
        } catch (IllegalArgumentException e) {
            return "redirect:/";
        }

        productoService.eliminarProductoCatalogo(tiendaEnum, nombre);

        return "redirect:/tienda/" + tienda;
    }

    // ─── HELPERS ─────────────────────────────────────────────────────────────

    @SuppressWarnings("unchecked")
    private ArrayList<Carrito> obtenerCarritos(HttpSession session) {
        ArrayList<Carrito> carritos = (ArrayList<Carrito>) session.getAttribute("carritos");
        if (carritos == null) {
            carritos = new ArrayList<>();
            session.setAttribute("carritos", carritos);
        }
        return carritos;
    }

    @SuppressWarnings("unchecked")
    private ArrayList<Carrito> obtenerHistorial(HttpSession session) {
        ArrayList<Carrito> historial = (ArrayList<Carrito>) session.getAttribute("historial");
        if (historial == null) {
            historial = new ArrayList<>();
            session.setAttribute("historial", historial);
        }
        return historial;
    }

    private String[] iconosDisponibles() {
        return new String[]{
            "apple", "banana", "beef", "beer", "bread-slice", "cake",
            "candy", "carrot", "cat", "cheese", "cherry", "chicken",
            "coffee", "cookie", "corn", "croissant", "cup-soda",
            "drumstick", "droplet", "egg", "fish", "flame", "grape",
            "ham", "ice-cream", "leaf", "lemon", "melon", "milk",
            "nut", "package", "pepper", "pizza", "popcorn",
            "salad", "sandwich", "shrimp", "soup", "wheat",
            "wine", "zap", "heart-pulse", "paw-print", "pill"
        };
    }

}