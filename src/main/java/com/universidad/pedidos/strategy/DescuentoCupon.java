package com.universidad.pedidos.strategy;

import org.springframework.stereotype.Service;

@Service
public class DescuentoCupon implements EstrategiaDescuento {

    private static final double VALOR = 15000;

    public double calcular(double subtotal) {
        return Math.min(subtotal, VALOR);
    }

    public String getNombre() {
        return "Cupon";
    }
}
