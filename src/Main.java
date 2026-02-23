import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        JFrame frame = new JFrame("Calculadora");
        frame.setSize(300, 300);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new FlowLayout());

        JTextField num1 = new JTextField(3);
        JTextField num2 = new JTextField(3);
        JButton botonSumar = new JButton("+");
        JButton botonRestar = new JButton("-");
        JButton botonMultiplicar = new JButton("*");
        JButton botonDividir = new JButton("/");

        frame.add(num1);
        frame.add(num2);
        frame.add(botonSumar);
        frame.add(botonRestar);
        frame.add(botonMultiplicar);
        frame.add(botonDividir);
        frame.setVisible(true);

        botonSumar.addActionListener(e ->
                JOptionPane.showMessageDialog(frame, "Resultado: " + (Double.parseDouble(num1.getText()) + Double.parseDouble(num2.getText()))));

        botonRestar.addActionListener(e ->
                JOptionPane.showMessageDialog(frame, "Resultado: " + (Double.parseDouble(num1.getText()) - Double.parseDouble(num2.getText()))));

        botonMultiplicar.addActionListener(e ->
                JOptionPane.showMessageDialog(frame, "Resultado: " + (Double.parseDouble(num1.getText()) * Double.parseDouble(num2.getText()))));

        botonDividir.addActionListener(e -> {
            double b = Double.parseDouble(num2.getText());
            if (b == 0) JOptionPane.showMessageDialog(frame, "Error: división por cero", "Error", JOptionPane.ERROR_MESSAGE);
            else        JOptionPane.showMessageDialog(frame, "Resultado: " + (Double.parseDouble(num1.getText()) / b));
        });
    }
}