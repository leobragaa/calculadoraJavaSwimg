package model;

import enums.CalculadoraEnums;
import controller.CalculadoraCTRL;

public class CalculadoraMODEL {
    private CalculadoraCTRL controller;

    public CalculadoraMODEL() {
        controller = new CalculadoraCTRL();
    }

    public void adicionarValor(String valor) {
        controller.adicionarValor(valor);
    }

    public void limpar() {
        controller.limpar();
    }

    public String getExpressao() {
        return controller.getExpressao();
    }

    public void setOperador(CalculadoraEnums operador) {
        controller.setOperador(operador);
    }

    public String calcular() {
        return controller.calcular();
    }
}
