package com.TP.Spring.Boot.Gestion.Productos.controller;

import com.TP.Spring.Boot.Gestion.Productos.dto.ActualizarStockDTO;
import com.TP.Spring.Boot.Gestion.Productos.dto.ProductoDTO;
import com.TP.Spring.Boot.Gestion.Productos.dto.ProductoResponseDTO;
import com.TP.Spring.Boot.Gestion.Productos.model.Categoria;
import com.TP.Spring.Boot.Gestion.Productos.service.ProductoService;
import io.swagger.v3.oas.annotations.tags.Tag;
import io.swagger.v3.oas.annotations.Operation;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/productos")
@RequiredArgsConstructor
@Tag(name = "Productos", description = "API REST para gestionar productos")
public class ProductoController {

    private final ProductoService service;

    @Operation(summary = "Listar todos los productos")
    @GetMapping
    public List<ProductoResponseDTO> listar() {
        return service.obtenerTodos();
    }

    @Operation(summary = "Obtener un producto por id")
    @GetMapping("/{id}")
    public ProductoResponseDTO obtenerPorId(@PathVariable Long id) {
        return service.obtenerPorId(id);
    }

    @Operation(summary = "Listar productos por categoría")
    @GetMapping("/categoria/{categoria}")
    public List<ProductoResponseDTO> listarPorCategoria(@PathVariable Categoria categoria) {
        return service.obtenerPorCategoria(categoria);
    }

    @Operation(summary = "Crear un nuevo producto")
    @PostMapping
    public ResponseEntity<ProductoResponseDTO> crear(@Valid @RequestBody ProductoDTO dto) {
        ProductoResponseDTO creado = service.crearProducto(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(creado);
    }

    @Operation(summary = "Actualizar un producto completo")
    @PutMapping("/{id}")
    public ProductoResponseDTO actualizar(@PathVariable Long id,
                                          @Valid @RequestBody ProductoDTO dto) {
        return service.actualizarProducto(id, dto);
    }

    @Operation(summary = "Actualizar solo el stock de un producto")
    @PatchMapping("/{id}/stock")
    public ProductoResponseDTO actualizarStock(@PathVariable Long id,
                                               @Valid @RequestBody ActualizarStockDTO dto) {
        return service.actualizarStock(id, dto.stock());
    }

    @Operation(summary = "Eliminar un producto")
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminarProducto(id);
        return ResponseEntity.noContent().build();
    }
}