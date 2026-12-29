import javax.swing.*;
import java.awt.*;

public class Main {

    public static void main(String[] args) {
        JFrame frame = new JFrame("Speed Typing App");
        frame.setSize(800, 500);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLocationRelativeTo(null);

        showLandingPage(frame);
        frame.setVisible(true);
    }

    private static void showLandingPage(JFrame frame) {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Speed Typing Game");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 32));

        JButton startButton = new JButton("Start");
        startButton.addActionListener(e -> showDifficultyMenu(frame));

        constraints.gridx = 0;
        constraints.gridy = 0;
        panel.add(titleLabel, constraints);

        constraints.gridy = 1;
        panel.add(startButton, constraints);

        frame.setContentPane(panel);
        frame.revalidate();
    }

    private static void showDifficultyMenu(JFrame frame) {
        JPanel panel = new JPanel(new GridBagLayout());
        GridBagConstraints constraints = new GridBagConstraints();
        constraints.insets = new Insets(10, 10, 10, 10);

        JLabel titleLabel = new JLabel("Select Difficulty");
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));

        JComboBox<String> difficultyMenu = new JComboBox<>(
                new String[]{"Easy", "Medium", "Hard"}
        );

        JButton continueButton = new JButton("Continue");
        continueButton.addActionListener(e ->
                showGame(frame, (String) difficultyMenu.getSelectedItem())
        );

        constraints.gridx = 0;
        constraints.gridy = 0;
        panel.add(titleLabel, constraints);

        constraints.gridy = 1;
        panel.add(difficultyMenu, constraints);

        constraints.gridy = 2;
        panel.add(continueButton, constraints);

        frame.setContentPane(panel);
        frame.revalidate();
    }

    private static void showGame(JFrame frame, String difficulty) {
        JPanel panel = new JPanel(new BorderLayout(10, 10));

        JLabel titleLabel = new JLabel("Speed Typing Test", SwingConstants.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 28));

        JTextArea textArea = new JTextArea("Click Start to begin the typing test.");
        textArea.setFont(new Font("Arial", Font.PLAIN, 18));
        textArea.setLineWrap(true);
        textArea.setWrapStyleWord(true);
        textArea.setEditable(false);

        JTextField typingField = new JTextField();
        typingField.setFont(new Font("Arial", Font.PLAIN, 18));

        JLabel timerLabel = new JLabel("Time: 60");
        JLabel correctLabel = new JLabel("Correct: 0");
        JLabel incorrectLabel = new JLabel("Incorrect: 0");
        JLabel wpmLabel = new JLabel("WPM: 0");
        JLabel accuracyLabel = new JLabel("Accuracy: 0%");

        JButton startButton = new JButton("Start");

        JPanel statsPanel = new JPanel();
        statsPanel.add(timerLabel);
        statsPanel.add(correctLabel);
        statsPanel.add(incorrectLabel);
        statsPanel.add(wpmLabel);
        statsPanel.add(accuracyLabel);

        JPanel bottomPanel = new JPanel(new BorderLayout(10, 10));
        bottomPanel.add(typingField, BorderLayout.CENTER);
        bottomPanel.add(startButton, BorderLayout.EAST);

        JPanel southPanel = new JPanel(new BorderLayout());
        southPanel.add(statsPanel, BorderLayout.NORTH);
        southPanel.add(bottomPanel, BorderLayout.SOUTH);

        panel.add(titleLabel, BorderLayout.NORTH);
        panel.add(new JScrollPane(textArea), BorderLayout.CENTER);
        panel.add(southPanel, BorderLayout.SOUTH);

        frame.setContentPane(panel);
        frame.revalidate();

        new TypingGame(
                frame,
                textArea,
                typingField,
                timerLabel,
                correctLabel,
                incorrectLabel,
                wpmLabel,
                accuracyLabel,
                startButton,
                difficulty
        );
    }
}
