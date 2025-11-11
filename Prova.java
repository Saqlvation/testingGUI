
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class Prova {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Calcolatrice");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(300, 200);
        JButton pulsante = new JButton("Cliccami!");
        frame.add(pulsante);
        pulsante.addActionListener(e -> {
            JOptionPane.showMessageDialog(frame, "Wow! sei riuscito a schiacciarmi"); // fa tipo un alert di js

        });

        frame.setVisible(true); // senza non compare la finestra

    }

}
