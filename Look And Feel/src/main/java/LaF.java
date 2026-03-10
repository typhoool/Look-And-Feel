import javax.swing.*;
import java.awt.*;

public class LaF extends JFrame {

    public LaF() {
        setTitle("Demo Look and Feel");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        panel.add(new JButton("Przycisk 1"));
        panel.add(new JButton("Przycisk 2"));
        panel.add(new JButton("Przycisk 3"));

        add(panel, BorderLayout.CENTER);
    }

    public static void main(String[] args) {

        // Wypisanie wszystkich dostępnych Look and Feel
        UIManager.LookAndFeelInfo[] lafs = UIManager.getInstalledLookAndFeels();

        System.out.println("Dostępne style Look and Feel:");
        for (UIManager.LookAndFeelInfo laf : lafs) {
            System.out.println("Nazwa: " + laf.getName());
            System.out.println("Klasa: " + laf.getClassName());
            System.out.println("-----------------------------");
        }

        // Uruchomienie GUI
        SwingUtilities.invokeLater(() -> {
            new LaF().setVisible(true);
        });
    }
}