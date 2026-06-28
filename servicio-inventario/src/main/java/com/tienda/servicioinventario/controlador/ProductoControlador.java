package com.tienda.servicioinventario.controlador;

import com.tienda.servicioinventario.dto.ProductoRespuesta;
import com.tienda.servicioinventario.dto.ProductoSolicitud;
import com.tienda.servicioinventario.servicio.ProductoServicio;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@Tag(name = "Productos", description = "Operaciones del servicio de inventario")
public class ProductoControlador {
    private final ProductoServicio productoServicio;

    public ProductoControlador(ProductoServicio productoServicio) {
        this.productoServicio = productoServicio;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    @Operation(summary = "Registrar un nuevo producto")
    public ProductoRespuesta crearProducto(@RequestBody ProductoSolicitud solicitud) {
        return productoServicio.crearProducto(solicitud);
    }

    @GetMapping
    @Operation(summary = "Listar productos")
    public List<ProductoRespuesta> listarProductos() {
        return productoServicio.listarProductos();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar producto por ID")
    public ProductoRespuesta buscarProducto(@PathVariable Long id) {
        return productoServicio.buscarProductoPorId(id);
    }

    @PutMapping("/{id}/descontar-stock")
    @Operation(summary = "Descontar stock de un producto")
    public ProductoRespuesta descontarStock(@PathVariable Long id, @RequestParam Integer cantidad) {
        return productoServicio.actualizarStock(id, cantidad);
    }
}
