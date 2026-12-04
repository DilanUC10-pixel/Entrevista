package com.example.taskmanager.service;

import com.example.taskmanager.model.ProductosModel;
import com.example.taskmanager.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {
    private final ProductoRepository productoRepository;

    public ProductosModel guardar(ProductosModel producto) {
        validar(producto);
        producto.setIDPRODUCTO(null);
        return productoRepository.save(producto);
    }

    public List<ProductosModel> listar(){
        return productoRepository.findAll();}

    public ProductosModel buscarPorId(Integer id){
        return productoRepository.findById(id).orElseThrow(() ->new RuntimeException("no se encontro el producto"));
    }

    public ProductosModel actualizar(Integer id, ProductosModel request) {

        ProductosModel producto = buscarPorId(id);
        producto.setNombre(request.getNombre());
        producto.setDescripcion(request.getDescripcion());
        producto.setPrecio(request.getPrecio());
        producto.setCantidad(request.getCantidad());
        return productoRepository.save(producto);
    }

    public void eliminar(Integer id) {
        ProductosModel adoptante = buscarPorId(id);
        productoRepository.delete(adoptante);
    }

    private void validar(ProductosModel producto) {
        if (producto.getNombre() == null || producto.getNombre().isBlank()) {
            throw error("El nombre es obligatorio");
        }
        if (producto.getNombre().length() > 100) {
            throw error("El nombre admite máximo 100 caracteres");
        }
        if (producto.getDescripcion() != null && producto.getDescripcion().length() > 255) {
            throw error("La descripción admite máximo 255 caracteres");
        }
        if (producto.getPrecio() == null || producto.getPrecio().compareTo(BigDecimal.ZERO) <= 0) {
            throw error("El precio es obligatorio y debe ser mayor a cero");
        }
        if (producto.getCantidad() == null || producto.getCantidad() < 0) {
            throw error("La cantidad es obligatoria y no puede ser negativa");
        }
    }

    private ResponseStatusException error(String mensaje) {
        return new ResponseStatusException(HttpStatus.BAD_REQUEST, mensaje);
    }
}
