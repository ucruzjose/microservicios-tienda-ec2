package com.tienda.serviciopedidos.repositorio;

import com.tienda.serviciopedidos.entidad.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PedidoRepositorio extends JpaRepository<Pedido, Long> {
}
