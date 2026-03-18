package com.universidad.pedidos.strategy;

import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CarritoService {

    private final List<EstrategiaDescuento> estrategias;
    private EstrategiaDescuento activa;

    public CarritoService(List<EstrategiaDescuento> estrategias) {
        this.estrategias = estrategias;
    }

    public void activarDescuento(String nombre) {
        this.activa = estrategias.stream()
                .filter(e -> e.getNombre().equalsIgnoreCase(nombre))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException("No existe"));
    }

    public double calcularTotal(double subtotal) {
        if (activa == null) return subtotal;
        return subtotal - activa.calcular(subtotal);
    }
}