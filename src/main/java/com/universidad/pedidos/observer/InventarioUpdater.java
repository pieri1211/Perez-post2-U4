package com.universidad.pedidos.observer;

import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Component
public class InventarioUpdater {

    @EventListener
    public void onConfirmado(PedidoConfirmadoEvent e) {
        System.out.println("[INVENTARIO] Stock reservado: " + e.getPedido().getId());
    }

    @EventListener
    public void onCancelado(PedidoCanceladoEvent e) {
        System.out.println("[INVENTARIO] Stock liberado: " + e.getPedido().getId());
    }
}