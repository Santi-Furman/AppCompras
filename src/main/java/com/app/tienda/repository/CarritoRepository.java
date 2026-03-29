package com.app.tienda.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.app.tienda.model.Carrito;

public interface CarritoRepository extends JpaRepository<Carrito, Long> {
}