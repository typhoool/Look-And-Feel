import com.formdev.flatlaf.FlatDarkLaf;
import com.formdev.flatlaf.FlatLightLaf;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class ProfessionalSettingsManager extends JFrame {

    public ProfessionalSettingsManager() {

        setTitle("Professional Settings Manager");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        createMenu();
        createUI();
    }

    private void createMenu() {

        JMenuBar menuBar = new JMenuBar();

        JMenu viewMenu = new JMenu("Widok");

        JMenuItem lightMode = new JMenuItem("Light Mode");
        JMenuItem darkMode = new JMenuItem("Dark Mode");

        lightMode.addActionListener(e -> changeTheme("light"));
        darkMode.addActionListener(e -> changeTheme("dark"));

        viewMenu.add(lightMode);
        viewMenu.add(darkMode);

        menuBar.add(viewMenu);

        setJMenuBar(menuBar);
    }

    private void createUI() {

        JPanel panel = new JPanel(new BorderLayout(10,10));

        JPanel topPanel = new JPanel();

        JTextField textField = new JTextField("Wpisz tekst...",15);
        JButton button = new JButton("Zatwierdź");
        JCheckBox checkBox = new JCheckBox("Aktywuj opcję");

        topPanel.add(textField);
        topPanel.add(button);
        topPanel.add(checkBox);

        panel.add(topPanel, BorderLayout.NORTH);

        String[] columns = {"ID","Imię","Stanowisko"};

        Object[][] data = {
                {"1","Jan","Programista"},
                {"2","Anna","Tester"},
                {"3","Piotr","Administrator"}
        };

        JTable table = new JTable(new DefaultTableModel(data,columns));

        JScrollPane scrollPane = new JScrollPane(table);

        panel.add(scrollPane, BorderLayout.CENTER);

        add(panel);
    }

    private void changeTheme(String theme) {

        try {

            if(theme.equals("dark")) {
                UIManager.setLookAndFeel(new FlatDarkLaf());
            }
            else {
                UIManager.setLookAndFeel(new FlatLightLaf());
            }

            SwingUtilities.updateComponentTreeUI(this);

        } catch(Exception ex) {
            ex.printStackTrace();
        }

    }

    public static void main(String[] args) {

        FlatLightLaf.setup();

        SwingUtilities.invokeLater(() -> {
            new ProfessionalSettingsManager().setVisible(true);
        });

    }
}