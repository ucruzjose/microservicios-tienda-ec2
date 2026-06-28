package com.tienda.serviciopedidos.servicio;

import com.tienda.serviciopedidos.cliente.InventarioCliente;
import com.tienda.serviciopedidos.dto.PedidoRespuesta;
import com.tienda.serviciopedidos.dto.PedidoSolicitud;
import com.tienda.serviciopedidos.dto.ProductoRespuesta;
import com.tienda.serviciopedidos.entidad.Pedido;
import com.tienda.serviciopedidos.mapeador.PedidoMapeador;
import com.tienda.serviciopedidos.repositorio.PedidoRepositorio;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoServicio {
    private final PedidoRepositorio pedidoRepositorio;
    private final PedidoMapeador pedidoMapeador;
    private final InventarioCliente inventarioCliente;

    public PedidoServicio(PedidoRepositorio pedidoRepositorio, PedidoMapeador pedidoMapeador, InventarioCliente inventarioCliente) {
        this.pedidoRepositorio = pedidoRepositorio;
        this.pedidoMapeador = pedidoMapeador;
        this.inventarioCliente = inventarioCliente;
    }

    public PedidoRespuesta crearPedido(PedidoSolicitud solicitud) {
        ProductoRespuesta producto = inventarioCliente.buscarProducto(solicitud.getProductoId());
        if (producto == null) {
            throw new RuntimeException("No se pudo consultar el producto en inventario");
        }
        if (producto.getStock() < solicitud.getCantidad()) {
            throw new RuntimeException("Stock insuficiente para crear el pedido");
        }

        inventarioCliente.descontarStock(solicitud.getProductoId(), solicitud.getCantidad());

        Pedido pedido = pedidoMapeador.convertirAEntidad(solicitud);
        pedido.setTotal(producto.getPrecio().multiply(java.math.BigDecimal.valueOf(solicitud.getCantidad())));
        pedido.setEstado("CONFIRMADO");
        pedido.setFechaRegistro(LocalDateTime.now());
        return pedidoMapeador.convertirARespuesta(pedidoRepositorio.save(pedido));
    }

    public List<PedidoRespuesta> listarPedidos() {
        return pedidoRepositorio.findAll().stream().map(pedidoMapeador::convertirARespuesta).toList();
    }
}
