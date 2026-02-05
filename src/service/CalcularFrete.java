package service;

import model.Pedido;

public class CalcularFrete {

    public double calcularValorFinal(Pedido pedido) {

        double frete;

        if (pedido.getValorTotal() < 500.00) {
            frete = 50.00;
        } else {
            frete = 0.0;
        }

        double impostos = pedido.getValorTotal() * 0.15;

        return pedido.getValorTotal() + frete + impostos;
    }
}
