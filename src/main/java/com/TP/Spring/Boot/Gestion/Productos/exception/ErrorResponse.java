package com.TP.Spring.Boot.Gestion.Productos.exception;

import java.time.LocalDateTime;

public record ErrorResponse(
    LocalDateTime timestamp,
    int status,
    String error,
    String path
) {}
