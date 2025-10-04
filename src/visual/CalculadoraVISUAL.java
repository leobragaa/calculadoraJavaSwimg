package visual;

import controller.CalculadoraCTRL;
import enums.CalculadoraEnums;
import java.awt.BorderLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextField;

public class CalculadoraVISUAL extends JFrame {

    private JTextField visor;
    private CalculadoraCTRL controller;

    public CalculadoraVISUAL() {
        setTitle("Calculadora");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(250, 300);
        setLocationRelativeTo(null);

        controller = new CalculadoraCTRL();

        visor = new JTextField("0");
        visor.setHorizontalAlignment(JTextField.RIGHT);
        visor.setEditable(false);

        JPanel painelBotoes = new JPanel(new GridLayout(5, 4, 5, 5));
        JPanel painelBotoes2 = new JPanel(new GridLayout(5, 1, 5, 5));

        String[] botoes = {
            "7", "8", "9",
            "4", "5", "6", 
            "1", "2", "3", 
            "0", ".", "=", 
            "", "", ""
        };

        String[] botoes2 = {
            "C",
            "+",
            "-",
            "×",
            "÷"
        };

        for (String textoBotao : botoes) {
            if (!textoBotao.isEmpty()) {
                JButton botao = new JButton(textoBotao);
                botao.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        processarBotao(textoBotao);
                    }
                });
                painelBotoes.add(botao);
            } else {
                painelBotoes.add(new JLabel()); // Espaço vazio
            }
        }

        for (String textoBotao : botoes2) {
            if (!textoBotao.isEmpty()) {
                JButton botao2 = new JButton(textoBotao);
                botao2.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent e) {
                        processarBotao(textoBotao);
                    }
                });
                painelBotoes2.add(botao2);
            } else {
                painelBotoes2.add(new JLabel()); // Espaço vazio
            }
        }

        setLayout(new BorderLayout(5, 5));
        add(visor, BorderLayout.NORTH);
        add(painelBotoes, BorderLayout.CENTER);
        add(painelBotoes2, BorderLayout.EAST);
    }

    private void processarBotao(String valor) {
        switch (valor) {
            case "C":
                controller.limpar();
                visor.setText("0");
                break;
            case "=":
                String resultado = controller.calcular();
                visor.setText(resultado);
                break;
            case "+":
                controller.setOperador(CalculadoraEnums.SOMA);
                visor.setText(controller.getExpressao());
                break;
            case "-":
                controller.setOperador(CalculadoraEnums.SUBTRACAO);
                visor.setText(controller.getExpressao());
                break;
            case "×":
                controller.setOperador(CalculadoraEnums.MULTIPLICACAO);
                visor.setText(controller.getExpressao());
                break;
            case "÷":
                controller.setOperador(CalculadoraEnums.DIVISAO);
                visor.setText(controller.getExpressao());
                break;
            default:
                controller.adicionarValor(valor);
                visor.setText(controller.getExpressao());
                break;
        }
    }

    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new CalculadoraVISUAL().setVisible(true);
            }
        });
    }
}

