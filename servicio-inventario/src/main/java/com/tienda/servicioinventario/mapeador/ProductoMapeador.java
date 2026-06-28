package com.tienda.servicioinventario.mapeador;

import com.tienda.servicioinventario.dto.ProductoRespuesta;
import com.tienda.servicioinventario.dto.ProductoSolicitud;
import com.tienda.servicioinventario.entidad.Producto;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface ProductoMapeador {
    Producto convertirAEntidad(ProductoSolicitud solicitud);
    ProductoRespuesta convertirARespuesta(Producto producto);
}
