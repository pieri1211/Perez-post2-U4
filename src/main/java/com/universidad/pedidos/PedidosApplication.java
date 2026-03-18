package com.universidad.pedidos;

import com.universidad.pedidos.modelo.Pedido;
import com.universidad.pedidos.observer.GestorPedidosService;
import com.universidad.pedidos.strategy.CarritoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import jakarta.annotation.PostConstruct;

@SpringBootApplication
public class PedidosApplication {

    @Autowired
    private GestorPedidosService gestorPedidosService;

    @Autowired
    private CarritoService carritoService;

    public static void main(String[] args) {
        SpringApplication.run(PedidosApplication.class, args);
    }

    @PostConstruct
    public void ejecutarDemo() {

        System.out.println("===== INICIO DEMO OBSERVER =====");

        Pedido pedido1 = new Pedido("P001");

        gestorPedidosService.confirmarPedido(pedido1);
        gestorPedidosService.cancelarPedido(pedido1);

        System.out.println("===== FIN DEMO OBSERVER =====\n");

        System.out.println("===== INICIO DEMO STRATEGY =====");

        double subtotal = 100000;

        carritoService.activarDescuento("Temporada");
        System.out.println("Total con Temporada: " + carritoService.calcularTotal(subtotal));

        carritoService.activarDescuento("VIP");
        System.out.println("Total con VIP: " + carritoService.calcularTotal(subtotal));

        carritoService.activarDescuento("Cupon");
        System.out.println("Total con Cupon: " + carritoService.calcularTotal(subtotal));

        System.out.println("===== FIN DEMO STRATEGY =====");
    }
}