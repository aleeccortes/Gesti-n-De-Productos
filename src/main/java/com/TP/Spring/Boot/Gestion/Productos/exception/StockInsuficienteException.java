package com.TP.Spring.Boot.Gestion.Productos.exception;

public class StockInsuficienteException extends RuntimeException{
    public StockInsuficienteException(String msg) {
        super(msg);
    }
}
