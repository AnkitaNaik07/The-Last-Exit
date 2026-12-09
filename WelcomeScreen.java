
import javax.swing.*;
import java.awt.*;
import java.awt.geom.RoundRectangle2D;

public class WelcomeScreen extends JFrame {

    private JTextField nameField;

    public WelcomeScreen() {

        setTitle("THE LAST EXIT");
        setSize(1100, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        ImageBackground background = new ImageBackground();
        background.setLayout(new GridBagLayout());

        // Main translucent welcome card
        JPanel card = new JPanel();
        card.setOpaque(false);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBorder(
            BorderFactory.createEmptyBorder(35, 55, 35, 55)
        );

        JLabel smallTitle = new JLabel("A MYSTERY ADVENTURE");
        smallTitle.setFont(new Font("Serif", Font.BOLD, 17));
        smallTitle.setForeground(new Color(190, 160, 255));
        smallTitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel title = new JLabel("THE LAST EXIT");
        title.setFont(new Font("Serif", Font.BOLD, 55));
        title.setForeground(Color.WHITE);
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel subtitle = new JLabel(
            "SIX LEVELS. ONE CHANCE TO ESCAPE."
        );
        subtitle.setFont(new Font("Arial", Font.BOLD, 13));
        subtitle.setForeground(new Color(180, 205, 255));
        subtitle.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel description = new JLabel(
            "Every mystery has a solution. Will you find yours?"
        );
        description.setFont(new Font("Serif", Font.ITALIC, 17));
        description.setForeground(Color.WHITE);
        description.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(smallTitle);
        card.add(Box.createVerticalStrut(15));
        card.add(title);
        card.add(Box.createVerticalStrut(12));
        card.add(subtitle);
        card.add(Box.createVerticalStrut(15));
        card.add(description);
        card.add(Box.createVerticalStrut(40));

        JLabel nameLabel = new JLabel("ENTER YOUR NAME");
        nameLabel.setFont(new Font("Arial", Font.BOLD, 13));
        nameLabel.setForeground(Color.WHITE);
        nameLabel.setAlignmentX(Component.CENTER_ALIGNMENT);

        nameField = new JTextField();
        nameField.setFont(new Font("Arial", Font.PLAIN, 18));
        nameField.setForeground(Color.WHITE);
        nameField.setCaretColor(Color.WHITE);
        nameField.setBackground(new Color(8, 13, 30));
        nameField.setHorizontalAlignment(JTextField.CENTER);
        nameField.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(120, 150, 255), 2
                ),
                BorderFactory.createEmptyBorder(10, 12, 10, 12)
            )
        );
        nameField.setMaximumSize(new Dimension(330, 48));

        card.add(nameLabel);
        card.add(Box.createVerticalStrut(12));
        card.add(nameField);
        card.add(Box.createVerticalStrut(25));

        JButton startButton = new JButton("ENTER THE MYSTERY");
        startButton.setFont(new Font("Arial", Font.BOLD, 15));
        startButton.setForeground(Color.WHITE);
        startButton.setBackground(new Color(90, 55, 180));
        startButton.setFocusPainted(false);
        startButton.setBorder(
            BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(
                    new Color(185, 145, 255), 2
                ),
                BorderFactory.createEmptyBorder(12, 25, 12, 25)
            )
        );
        startButton.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );
        startButton.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(startButton);
        card.add(Box.createVerticalStrut(25));

        JLabel footer = new JLabel(
            "THE DOOR IS LOCKED. YOUR JOURNEY BEGINS NOW."
        );
        footer.setFont(new Font("Arial", Font.BOLD, 11));
        footer.setForeground(new Color(210, 190, 255));
        footer.setAlignmentX(Component.CENTER_ALIGNMENT);

        card.add(footer);

        // Add translucent dark background behind the content
        JPanel glass = new JPanel(new GridBagLayout()) {
            @Override
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );
                g2.setColor(new Color(5, 8, 25, 205));
                g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 35, 35
                );
                g2.setColor(new Color(145, 130, 255, 150));
                g2.setStroke(new BasicStroke(2));
                g2.drawRoundRect(
                    1, 1, getWidth() - 3, getHeight() - 3,
                    35, 35
                );
                g2.dispose();
            }
        };

        glass.setOpaque(false);
        glass.add(card);
        glass.setPreferredSize(new Dimension(650, 530));

        background.add(glass);
        add(background);

        startButton.addActionListener(e -> {
            String playerName = nameField.getText().trim();

            if (playerName.isEmpty()) {
                JOptionPane.showMessageDialog(
                    this,
                    "Enter your name before entering the mystery!"
                );
            } else {
                dispose();
                new PuzzleScreen(playerName);
            }
        });

        nameField.addActionListener(e -> startButton.doClick());

        setVisible(true);
    }

    // Loads and paints the mansion background image
    private class ImageBackground extends JPanel {

        private Image backgroundImage;

        ImageBackground() {
            java.io.File imageFile = findAsset();

            if (imageFile.exists()) {
                backgroundImage =
                    new ImageIcon(imageFile.getPath()).getImage();
            } else {
                JOptionPane.showMessageDialog(
                    WelcomeScreen.this,
                    "Background image not found!\n" +
                    "Check assets/mansion.png"
                );
            }
        }

        private java.io.File findAsset() {
            java.io.File workingDirectoryAsset =
                new java.io.File("assets/mansion.png");
            if (workingDirectoryAsset.exists()) {
                return workingDirectoryAsset;
            }

            try {
                java.io.File codeLocation =
                    new java.io.File(
                        Main.class.getProtectionDomain()
                            .getCodeSource()
                            .getLocation()
                            .toURI()
                    );
                java.io.File projectAsset =
                    new java.io.File(codeLocation.getParentFile(), "assets/mansion.png");
                if (projectAsset.exists()) {
                    return projectAsset;
                }

                return new java.io.File(codeLocation, "assets/mansion.png");
            } catch (Exception ex) {
                return workingDirectoryAsset;
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            if (backgroundImage != null) {
                g2.drawImage(
                    backgroundImage,
                    0, 0, getWidth(), getHeight(), this
                );
            } else {
                g2.setColor(new Color(8, 10, 30));
                g2.fillRect(0, 0, getWidth(), getHeight());
            }

            // Dark overlay for readable text
            g2.setColor(new Color(3, 5, 20, 90));
            g2.fillRect(0, 0, getWidth(), getHeight());

            g2.dispose();
        }
    }
}
