import javax.swing.*;
import java.util.Random;

public class AdivinaApp {

    public static void main(String[] args) {

        Random rand = new Random();
        int numeroSecreto = rand.nextInt(100) + 1;

        JFrame ventana = new JFrame("Adivina el número");
        ventana.setSize(400, 200);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(null);

        JLabel texto = new JLabel("Adivina un número del 1 al 100");
        texto.setBounds(50, 20, 300, 20);

        JTextField input = new JTextField();
        input.setBounds(50, 60, 100, 30);

        JButton boton = new JButton("Probar");
        boton.setBounds(160, 60, 100, 30);

        JLabel resultado = new JLabel("");
        resultado.setBounds(50, 100, 300, 20);

        boton.addActionListener(e -> {
            int intento = Integer.parseInt(input.getText());

            if (intento < numeroSecreto) {
                resultado.setText("Más alto");
            } else if (intento > numeroSecreto) {
                resultado.setText("Más bajo");
            } else {
                resultado.setText("¡Correcto!");
            }
        });

        ventana.add(texto);
        ventana.add(input);
        ventana.add(boton);
        ventana.add(resultado);

        ventana.setVisible(true);
    }
}