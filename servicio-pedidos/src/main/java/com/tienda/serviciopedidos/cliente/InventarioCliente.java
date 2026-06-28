package com.tienda.serviciopedidos.cliente;

import com.tienda.serviciopedidos.dto.ProductoRespuesta;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class InventarioCliente {
    private final RestTemplate restTemplate;
    private final String inventarioUrl;

    public InventarioCliente(RestTemplate restTemplate, @Value("${inventario.url}") String inventarioUrl) {
        this.restTemplate = restTemplate;
        this.inventarioUrl = inventarioUrl;
    }

    public ProductoRespuesta buscarProducto(Long productoId) {
        return restTemplate.getForObject(inventarioUrl + "/api/productos/" + productoId, ProductoRespuesta.class);
    }

    public void descontarStock(Long productoId, Integer cantidad) {
        restTemplate.put(inventarioUrl + "/api/productos/" + productoId + "/descontar-stock?cantidad=" + cantidad, null);
    }
}
