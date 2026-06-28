package com.tienda.servicioinventario.servicio;

import com.tienda.servicioinventario.dto.ProductoRespuesta;
import com.tienda.servicioinventario.dto.ProductoSolicitud;
import com.tienda.servicioinventario.entidad.Producto;
import com.tienda.servicioinventario.mapeador.ProductoMapeador;
import com.tienda.servicioinventario.repositorio.ProductoRepositorio;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductoServicio {
    private final ProductoRepositorio productoRepositorio;
    private final ProductoMapeador productoMapeador;

    public ProductoServicio(ProductoRepositorio productoRepositorio, ProductoMapeador productoMapeador) {
        this.productoRepositorio = productoRepositorio;
        this.productoMapeador = productoMapeador;
    }

    public ProductoRespuesta crearProducto(ProductoSolicitud solicitud) {
        Producto producto = productoMapeador.convertirAEntidad(solicitud);
        return productoMapeador.convertirARespuesta(productoRepositorio.save(producto));
    }

    public List<ProductoRespuesta> listarProductos() {
        return productoRepositorio.findAll().stream().map(productoMapeador::convertirARespuesta).toList();
    }

    public ProductoRespuesta buscarProductoPorId(Long id) {
        Producto producto = productoRepositorio.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        return productoMapeador.convertirARespuesta(producto);
    }

    public ProductoRespuesta actualizarStock(Long id, Integer cantidadComprada) {
        Producto producto = productoRepositorio.findById(id).orElseThrow(() -> new RuntimeException("Producto no encontrado"));
        if (producto.getStock() < cantidadComprada) {
            throw new RuntimeException("Stock insuficiente para realizar el pedido");
        }
        producto.setStock(producto.getStock() - cantidadComprada);
        return productoMapeador.convertirARespuesta(productoRepositorio.save(producto));
    }
}
