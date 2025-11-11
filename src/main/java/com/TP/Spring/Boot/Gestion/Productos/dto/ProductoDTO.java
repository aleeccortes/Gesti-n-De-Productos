package com.TP.Spring.Boot.Gestion.Productos.dto;

import com.TP.Spring.Boot.Gestion.Productos.model.Categoria;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.*;

@Schema(description = "DTO para crear o actualizar un producto")
public record ProductoDTO(
        @NotBlank
        @Size(min = 3, max = 100)
        @Schema(description = "Nombre del producto", example = "Notebook Lenovo 15")
        String nombre,

        @Size(max = 500)
        @Schema(description = "Descripción del producto", example = "Notebook con 16GB de RAM")
        String descripcion,

        @NotNull
        @DecimalMin(value = "0.01", message = "El precio debe ser mayor a 0")
        @Schema(description = "Precio del producto", example = "599.99")
        Double precio,

        @NotNull
        @Min(value = 0, message = "El stock no puede ser negativo")
        @Schema(description = "Stock disponible", example = "10")
        Integer stock,

        @NotNull
        @Schema(description = "Categoría del producto", example = "ELECTRONICA")
        Categoria categoria
) {}
