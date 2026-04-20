import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class PasswordGeneratorUI extends JFrame {
    private JTextArea outputArea;

    public PasswordGeneratorUI() {
        setTitle("Password Generator");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Create tabs for different functionalities
        JTabbedPane tabbedPane = new JTabbedPane();

        // Generate Password Tab
        JPanel generatePanel = createGeneratePanel();
        tabbedPane.addTab("Generate Password", generatePanel);

        // Check Password Tab
        JPanel checkPanel = createCheckPanel();
        tabbedPane.addTab("Check Password", checkPanel);

        // Useful Info Tab
        JPanel infoPanel = createInfoPanel();
        tabbedPane.addTab("Useful Information", infoPanel);

        add(tabbedPane, BorderLayout.CENTER);

        // Output area at the bottom
        outputArea = new JTextArea(5, 50);
        outputArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(outputArea);
        add(scrollPane, BorderLayout.SOUTH);

        setVisible(true);
    }

    private JPanel createGeneratePanel() {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);

        // Checkboxes
        JCheckBox upperCheck = new JCheckBox("Include Uppercase Letters");
        JCheckBox lowerCheck = new JCheckBox("Include Lowercase Letters");
        JCheckBox numCheck = new JCheckBox("Include Numbers");
        JCheckBox symCheck = new JCheckBox("Include Symbols");

        // Length input
        JLabel lengthLabel = new JLabel("Password Length:");
        JTextField lengthField = new JTextField("12", 5);

        // Generate button
        JButton generateButton = new JButton("Generate Password");

        // Layout
        gbc.gridx = 0; gbc.gridy = 0; gbc.gridwidth = 2;
        panel.add(upperCheck, gbc);
        gbc.gridy = 1;
        panel.add(lowerCheck, gbc);
        gbc.gridy = 2;
        panel.add(numCheck, gbc);
        gbc.gridy = 3;
        panel.add(symCheck, gbc);
        gbc.gridy = 4; gbc.gridwidth = 1;
        panel.add(lengthLabel, gbc);
        gbc.gridx = 1;
        panel.add(lengthField, gbc);
        gbc.gridx = 0; gbc.gridy = 5; gbc.gridwidth = 2;
        panel.add(generateButton, gbc);

        generateButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    boolean includeUpper = upperCheck.isSelected();
                    boolean includeLower = lowerCheck.isSelected();
                    boolean includeNum = numCheck.isSelected();
                    boolean includeSym = symCheck.isSelected();
                    int length = Integer.parseInt(lengthField.getText());

                    if (!includeUpper && !includeLower && !includeNum && !includeSym) {
                        outputArea.setText("Please select at least one character type.");
                        return;
                    }

                    Generator gen = new Generator(includeUpper, includeLower, includeNum, includeSym);
                    Password password = gen.GeneratePassword(length);
                    outputArea.setText("Generated Password: " + password.toString());
                } catch (NumberFormatException ex) {
                    outputArea.setText("Please enter a valid number for length.");
                }
            }
        });

        return panel;
    }

    private JPanel createCheckPanel() {
        JPanel panel = new JPanel(new FlowLayout());

        JLabel label = new JLabel("Enter Password:");
        JTextField passwordField = new JTextField(20);
        JButton checkButton = new JButton("Check Strength");

        panel.add(label);
        panel.add(passwordField);
        panel.add(checkButton);

        checkButton.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String password = passwordField.getText();
                if (password.isEmpty()) {
                    outputArea.setText("Please enter a password to check.");
                    return;
                }
                Password p = new Password(password);
                outputArea.setText(p.calculateScore());
            }
        });

        return panel;
    }

    private JPanel createInfoPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        JTextArea infoArea = new JTextArea();
        infoArea.setEditable(false);
        infoArea.setText("Use a minimum password length of 8 or more characters if permitted\n" +
                "Include lowercase and uppercase alphabetic characters, numbers and symbols if permitted\n" +
                "Generate passwords randomly where feasible\n" +
                "Avoid using the same password twice (e.g., across multiple user accounts and/or software systems)\n" +
                "Avoid character repetition, keyboard patterns, dictionary words, letter or number sequences,\n" +
                "usernames, relative or pet names, romantic links (current or past) and biographical information (e.g., ID numbers, ancestors' names or dates).\n" +
                "Avoid using information that the user's colleagues and/or acquaintances might know to be associated with the user\n" +
                "Do not use passwords which consist wholly of any simple combination of the aforementioned weak components");
        JScrollPane scrollPane = new JScrollPane(infoArea);
        panel.add(scrollPane, BorderLayout.CENTER);
        return panel;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new PasswordGeneratorUI());
    }
}
