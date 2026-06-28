package com.tienda.servicioinventario.repositorio;

import com.tienda.servicioinventario.entidad.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepositorio extends JpaRepository<Producto, Long> {
}
