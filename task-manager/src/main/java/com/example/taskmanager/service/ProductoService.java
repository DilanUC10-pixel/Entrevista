package com.example.taskmanager.service;

import com.example.taskmanager.model.ProductosModel;
import com.example.taskmanager.repository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {
    private final ProductoRepository productoRepository;

    public ProductosModel guardar(ProductosModel producto) {
        return productoRepository.save(producto);
    }

    public List<ProductosModel> listar(){
        return productoRepository.findAll();}

    public ProductosModel buscarPorId(Integer id){
        return productoRepository.findById(id).orElseThrow(() ->new RuntimeException("no se encontro el producto"));
    }

    public ProductosModel actualizar(Integer id, ProductosModel request) {

        ProductosModel produto = buscarPorId(id);
        produto.setNombre(request.getNombre());
        produto.setDescripcion(request.getDescripcion());
        produto.setPrecio(request.getPrecio());
        produto.setCantidad(request.getCantidad());
        return productoRepository.save(produto);
    }

    public void eliminar(Integer id) {
        ProductosModel adoptante = buscarPorId(id);
        productoRepository.delete(adoptante);
    }
}
