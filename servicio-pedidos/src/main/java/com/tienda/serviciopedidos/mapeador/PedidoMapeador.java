package com.tienda.serviciopedidos.mapeador;

import com.tienda.serviciopedidos.dto.PedidoRespuesta;
import com.tienda.serviciopedidos.dto.PedidoSolicitud;
import com.tienda.serviciopedidos.entidad.Pedido;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface PedidoMapeador {
    Pedido convertirAEntidad(PedidoSolicitud solicitud);
    PedidoRespuesta convertirARespuesta(Pedido pedido);
}
