package com.TP.Spring.Boot.Gestion.Productos.service;

import com.TP.Spring.Boot.Gestion.Productos.dto.ProductoDTO;
import com.TP.Spring.Boot.Gestion.Productos.dto.ProductoResponseDTO;
import com.TP.Spring.Boot.Gestion.Productos.exception.ProductoNotFoundException;
import com.TP.Spring.Boot.Gestion.Productos.model.Categoria;
import com.TP.Spring.Boot.Gestion.Productos.model.Producto;
import com.TP.Spring.Boot.Gestion.Productos.respository.ProductoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductoService {

    private final ProductoRepository repository;

    // crear
    public ProductoResponseDTO crearProducto(ProductoDTO dto) {
        Producto producto = dtoToEntity(dto);
        Producto guardado = repository.save(producto);
        return entityToResponse(guardado);
    }

    // listar todos
    public List<ProductoResponseDTO> obtenerTodos() {
        return repository.findAll()
                .stream()
                .map(this::entityToResponse)   // programación funcional
                .toList();
    }

    // obtenerpor id
    public ProductoResponseDTO obtenerPorId(Long id) {
        Producto p = repository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));
        return entityToResponse(p);
    }

    // obtener por categoria
    public List<ProductoResponseDTO> obtenerPorCategoria(Categoria categoria) {
        return repository.findByCategoria(categoria)
                .stream()
                .map(this::entityToResponse)
                .toList();
    }

    // actualizar completo
    public ProductoResponseDTO actualizarProducto(Long id, ProductoDTO dto) {
        Producto existente = repository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));

        existente.setNombre(dto.nombre());
        existente.setDescripcion(dto.descripcion());
        existente.setPrecio(dto.precio());
        existente.setStock(dto.stock());
        existente.setCategoria(dto.categoria());

        Producto actualizado = repository.save(existente);
        return entityToResponse(actualizado);
    }

    // actualizar solo stock
    public ProductoResponseDTO actualizarStock(Long id, Integer nuevoStock) {
        Producto existente = repository.findById(id)
                .orElseThrow(() -> new ProductoNotFoundException(id));

        existente.setStock(nuevoStock);
        Producto actualizado = repository.save(existente);
        return entityToResponse(actualizado);
    }

    // eliminar
    public void eliminarProducto(Long id) {
        if (!repository.existsById(id)) {
            throw new ProductoNotFoundException(id);
        }
        repository.deleteById(id);
    }

    // helpers de mapeo
    private Producto dtoToEntity(ProductoDTO dto) {
        return Producto.builder()
                .nombre(dto.nombre())
                .descripcion(dto.descripcion())
                .precio(dto.precio())
                .stock(dto.stock())
                .categoria(dto.categoria())
                .build();
    }

    private ProductoResponseDTO entityToResponse(Producto p) {
        return new ProductoResponseDTO(
                p.getId(),
                p.getNombre(),
                p.getDescripcion(),
                p.getPrecio(),
                p.getStock(),
                p.getCategoria()
        );
    }
}

