package com.app.tienda.controller;

import com.app.tienda.model.*;
import com.app.tienda.service.ProductoService;
import com.app.tienda.repository.CarritoRepository;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpSession;

import java.util.List;

@Controller
public class TiendaController {

    private final ProductoService productoService;
    private final CarritoRepository carritoRepository;

    public TiendaController(ProductoService productoService,
                            CarritoRepository carritoRepository) {
        this.productoService = productoService;
        this.carritoRepository = carritoRepository;
    }

    @GetMapping("/")
    public String home(Model model, HttpSession session) {

        model.addAttribute("tiendas", Tienda.values());

        // 👇 TRAER TODOS LOS CARRITOS DESDE DB
        List<Carrito> carritos = carritoRepository.findAll();
        model.addAttribute("carritos", carritos);

        return "index";
    }

    @PostMapping("/crear-carrito")
    public String crearCarrito() {

        Carrito carrito = new Carrito();

        // 👇 GUARDAR EN BASE DE DATOS
        carritoRepository.save(carrito);

        return "redirect:/";
    }

    @GetMapping("/tienda/{nombre}")
    public String tienda(@PathVariable String nombre, Model model) {

        Tienda tienda = Tienda.valueOf(nombre);

        model.addAttribute("productos",
                productoService.obtenerProductos(tienda));

        model.addAttribute("tienda", tienda);

        return "tienda";
    }
}