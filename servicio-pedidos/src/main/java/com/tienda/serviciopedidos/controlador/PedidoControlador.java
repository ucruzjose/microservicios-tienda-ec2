package com.tienda.serviciopedidos.controlador;

import com.tienda.serviciopedidos.dto.PedidoRespuesta;
import com.tienda.serviciopedidos.dto.PedidoSolicitud;
import com.tienda.serviciopedidos.servicio.PedidoServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pedidos")
@Tag(name = "Pedidos", description = "Operaciones del servicio de pedidos")
public class PedidoControlador {
    private final PedidoServicio pedidoServicio;

    public PedidoControlador(PedidoServicio pedidoServicio) {
        this.pedidoServicio = pedidoServicio;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Crear pedido y descontar stock desde inventario")
    public PedidoRespuesta crearPedido(@RequestBody PedidoSolicitud solicitud) {
        return pedidoServicio.crearPedido(solicitud);
    }

    @GetMapping
    @Operation(summary = "Listar pedidos")
    public List<PedidoRespuesta> listarPedidos() {
        return pedidoServicio.listarPedidos();
    }
}
