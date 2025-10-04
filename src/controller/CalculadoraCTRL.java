package controller;

import enums.CalculadoraEnums;

public class CalculadoraCTRL {
    private StringBuilder expressao;
    private CalculadoraEnums operadorAtual;
    private double numeroAnterior;

    public CalculadoraCTRL() {
        expressao = new StringBuilder();
        limpar();
    }

    public void limpar() {
        expressao.setLength(0);
        operadorAtual = null;
        numeroAnterior = 0;
    }

    public void adicionarValor(String valor) {
        expressao.append(valor);
    }

    public String getExpressao() {
        return expressao.toString();
    }

    public void setOperador(CalculadoraEnums operador) {
        if (expressao.length() > 0) {
            numeroAnterior = Double.parseDouble(expressao.toString());
            operadorAtual = operador;
            expressao.setLength(0); // Clear the expression for the next number
        }
    }

    public String calcular() {
        if (expressao.length() > 0 && operadorAtual != null) {
            double numeroAtual = Double.parseDouble(expressao.toString());
            double resultado = 0;

            switch (operadorAtual) {
                case SOMA:
                    resultado = numeroAnterior + numeroAtual;
                    break;
                case SUBTRACAO:
                    resultado = numeroAnterior - numeroAtual;
                    break;
                case MULTIPLICACAO:
                    resultado = numeroAnterior * numeroAtual;
                    break;
                case DIVISAO:
                    if (numeroAtual != 0) {
                        resultado = numeroAnterior / numeroAtual;
                    } else {
                        return "Erro: Divisão por zero";
                    }
                    break;
                default:
                    return "Erro: Operador inválido";
            }

            expressao.setLength(0);
            expressao.append(resultado);
            operadorAtual = null; 
            numeroAnterior = 0; 

            return expressao.toString();
        } else {
            return expressao.toString(); 
        }
    }
}