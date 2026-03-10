import javax.swing.*;
import java.awt.event.ActionEvent;

public class Dynamiczne extends JFrame {

    private JComboBox<String> lafComboBox;

    public Dynamiczne() {

        setTitle("Dynamiczna zmiana Look and Feel");
        setSize(400, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();

        JLabel label = new JLabel("Wybierz styl:");
        panel.add(label);

        String[] styles = {"Metal", "Nimbus", "Motif"};
        lafComboBox = new JComboBox<>(styles);
        panel.add(lafComboBox);

        panel.add(new JButton("Przycisk 1"));
        panel.add(new JButton("Przycisk 2"));

        add(panel);

        // Obsługa zmiany stylu
        lafComboBox.addActionListener(this::changeLookAndFeel);
    }

    private void changeLookAndFeel(ActionEvent e) {
        String selected = (String) lafComboBox.getSelectedItem();

        try {

            switch (selected) {

                case "Metal":
                    UIManager.setLookAndFeel(
                            "javax.swing.plaf.metal.MetalLookAndFeel");
                    break;

                case "Nimbus":
                    UIManager.setLookAndFeel(
                            "javax.swing.plaf.nimbus.NimbusLookAndFeel");
                    break;

                case "Motif":
                    UIManager.setLookAndFeel(
                            "com.sun.java.swing.plaf.motif.MotifLookAndFeel");
                    break;
            }

            // Aktualizacja wyglądu całego okna
            SwingUtilities.updateComponentTreeUI(this);

        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new Dynamiczne().setVisible(true);
        });

    }
}