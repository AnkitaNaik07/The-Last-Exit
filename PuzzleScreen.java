
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;

public class PuzzleScreen extends JFrame {

    private JTextField answerField;
    private JLabel timerLabel;
    private JLabel messageLabel;
    private JLabel levelLabel;
    private JLabel puzzleTitle;
    private JLabel subtitle;
    private JLabel riddle;

    private String playerName;
    private int timeLeft = 60;
    private int challengeIndex;

    private Timer countdown;
    private Timer glowTimer;

    private float glow = 0;

    private final Color GOLD = new Color(255, 195, 90);
    private final Color PURPLE = new Color(155, 105, 255);
    private final Color DARK = new Color(10, 9, 28);

    private final String[] puzzleTitles = {
        "THE HIDDEN CLUE",
        "THE ECHOING HALL",
        "THE CLOCKWORK ROOM",
        "THE FLOODED CELLAR",
        "THE MIRROR CHAMBER",
        "THE FINAL SEAL"
    };

    private final String[] puzzleSubtitles = {
        "The first lock is waiting for the right answer.",
        "Listen closely. Every answer leaves a trace.",
        "The gears turn, but time itself has no hands.",
        "Find what survives the rising water.",
        "What can repeat your words without understanding them?",
        "One final answer will decide whether you escape."
    };

    private final String[] puzzleRiddles = {
        "<html><center>I have keys but no locks.<br>I have space but no room.<br>You can enter, but you cannot go outside.</center></html>",
        "<html><center>Forward I am heavy; backward I am not.<br>What am I?</center></html>",
        "<html><center>I have a face and two hands,<br>but no arms or legs.<br>What am I?</center></html>",
        "<html><center>The more I work, the wetter I get.<br>What am I?</center></html>",
        "<html><center>I can answer you without a voice<br>and repeat your words without understanding.<br>What am I?</center></html>",
        "<html><center>I am always in front of you,<br>but can never be seen.<br>What am I?</center></html>"
    };

    private final String[] answers = {
        "keyboard",
        "ton",
        "clock",
        "towel",
        "echo",
        "future"
    };

    private final String[] hintTexts = {
        "It has many keys, but opens no ordinary door.<br><br>Look for it on a computer.",
        "Read the word aloud: one ton becomes what when reversed?",
        "You can find one on a wall or wear one on your wrist.",
        "You use it after washing your hands or taking a shower.",
        "You may hear it return your voice in a cave or empty hall.",
        "It has not happened yet, but we spend our lives moving toward it."
    };

    public PuzzleScreen(String playerName) {

        this.playerName = playerName;

        setTitle("THE LAST EXIT | LEVEL 01");
        setSize(1000, 680);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        BackgroundPanel background = new BackgroundPanel();
        background.setLayout(null);

        // Top title
        JLabel gameTitle = new JLabel("T H E   L A S T   E X I T");
        gameTitle.setFont(new Font("Serif", Font.BOLD, 19));
        gameTitle.setForeground(Color.WHITE);
        gameTitle.setBounds(45, 20, 350, 35);
        background.add(gameTitle);

        JLabel playerLabel = new JLabel(
            "PLAYER: " + playerName.toUpperCase()
        );
        playerLabel.setFont(new Font("Arial", Font.BOLD, 13));
        playerLabel.setForeground(new Color(220, 200, 255));
        playerLabel.setHorizontalAlignment(SwingConstants.RIGHT);
        playerLabel.setBounds(690, 20, 260, 35);
        background.add(playerLabel);

        levelLabel = new JLabel();
        levelLabel.setFont(new Font("Arial", Font.BOLD, 14));
        levelLabel.setForeground(PURPLE);
        levelLabel.setHorizontalAlignment(SwingConstants.CENTER);
        levelLabel.setBounds(350, 75, 300, 25);
        background.add(levelLabel);

        puzzleTitle = new JLabel("THE HIDDEN CLUE");
        puzzleTitle.setFont(new Font("Serif", Font.BOLD, 39));
        puzzleTitle.setForeground(Color.WHITE);
        puzzleTitle.setHorizontalAlignment(SwingConstants.CENTER);
        puzzleTitle.setBounds(180, 105, 640, 55);
        background.add(puzzleTitle);

        subtitle = new JLabel(
            "One question stands between you and the next door."
        );
        subtitle.setFont(new Font("Serif", Font.ITALIC, 16));
        subtitle.setForeground(new Color(220, 215, 240));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        subtitle.setBounds(180, 155, 640, 30);
        background.add(subtitle);

        // Timer panel
        JPanel timerPanel = new JPanel();
        timerPanel.setBackground(new Color(25, 22, 55, 225));
        timerPanel.setBounds(370, 205, 260, 48);
        timerPanel.setBorder(
            BorderFactory.createLineBorder(
                new Color(130, 100, 190), 1
            )
        );
        timerPanel.setLayout(null);
        background.add(timerPanel);

        JLabel timeText = new JLabel("TIME REMAINING");
        timeText.setForeground(Color.LIGHT_GRAY);
        timeText.setFont(new Font("Arial", Font.BOLD, 11));
        timeText.setBounds(18, 12, 125, 25);
        timerPanel.add(timeText);

        timerLabel = new JLabel("01:00");
        timerLabel.setForeground(new Color(255, 105, 180));
        timerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        timerLabel.setBounds(155, 8, 90, 30);
        timerPanel.add(timerLabel);

        // Mystery card
        JPanel mysteryPanel = new JPanel();
        mysteryPanel.setLayout(null);
        mysteryPanel.setBackground(new Color(15, 17, 43, 235));
        mysteryPanel.setBorder(
            BorderFactory.createLineBorder(
                new Color(145, 115, 210), 2
            )
        );
        mysteryPanel.setBounds(155, 285, 690, 190);
        background.add(mysteryPanel);

        JLabel mysteryHeading = new JLabel("✦  THE MYSTERY  ✦");
        mysteryHeading.setFont(new Font("Serif", Font.BOLD, 16));
        mysteryHeading.setForeground(new Color(205, 155, 255));
        mysteryHeading.setHorizontalAlignment(SwingConstants.CENTER);
        mysteryHeading.setBounds(100, 15, 490, 30);
        mysteryPanel.add(mysteryHeading);

        riddle = new JLabel(
            "<html><center>" +
            "I have keys but no locks.<br><br>" +
            "I have space but no room.<br><br>" +
            "You can enter, but you cannot go outside." +
            "</center></html>"
        );
        riddle.setFont(new Font("Serif", Font.PLAIN, 18));
        riddle.setForeground(Color.WHITE);
        riddle.setHorizontalAlignment(SwingConstants.CENTER);
        riddle.setBounds(35, 45, 620, 135);
        mysteryPanel.add(riddle);

        // Answer label
        JLabel answerTitle = new JLabel("ENTER YOUR ANSWER");
        answerTitle.setFont(new Font("Arial", Font.BOLD, 12));
        answerTitle.setForeground(new Color(210, 195, 245));
        answerTitle.setHorizontalAlignment(SwingConstants.CENTER);
        answerTitle.setBounds(300, 490, 400, 25);
        background.add(answerTitle);

        answerField = new JTextField();
        answerField.setFont(new Font("Arial", Font.PLAIN, 18));
        answerField.setHorizontalAlignment(JTextField.CENTER);
        answerField.setForeground(Color.WHITE);
        answerField.setCaretColor(Color.WHITE);
        answerField.setBackground(new Color(9, 12, 30));
        answerField.setBorder(
            BorderFactory.createLineBorder(
                new Color(120, 145, 220), 2
            )
        );
        answerField.setBounds(280, 520, 440, 43);
        background.add(answerField);

        // Unlock button
        JButton unlockButton = createButton(
            "UNLOCK THE DOOR", PURPLE
        );
        unlockButton.setBounds(280, 580, 215, 43);
        background.add(unlockButton);

        // Hint button
        JButton hintButton = createButton(
            "✦  GET A HINT", new Color(45, 65, 105)
        );
        hintButton.setBounds(510, 580, 210, 43);
        background.add(hintButton);

        messageLabel = new JLabel("Think carefully... time is precious!");
        messageLabel.setFont(new Font("Serif", Font.ITALIC, 13));
        messageLabel.setForeground(GOLD);
        messageLabel.setHorizontalAlignment(SwingConstants.CENTER);
        messageLabel.setBounds(250, 630, 500, 25);
        background.add(messageLabel);

        unlockButton.addActionListener(e -> checkAnswer());

        answerField.addActionListener(e -> checkAnswer());

        hintButton.addActionListener(e -> showHintPanel());

        add(background);

        configureChallenge(0);
        setVisible(true);

        startGlowAnimation();
        startTimer();
    }

    private JButton createButton(String text, Color color) {

        JButton button = new JButton(text);
        button.setFont(new Font("Arial", Font.BOLD, 13));
        button.setForeground(Color.WHITE);
        button.setBackground(color);
        button.setFocusPainted(false);
        button.setBorder(
            BorderFactory.createLineBorder(
                new Color(190, 155, 255), 2
            )
        );
        button.setCursor(
            new Cursor(Cursor.HAND_CURSOR)
        );

        button.addMouseListener(new MouseAdapter() {

            public void mouseEntered(MouseEvent e) {
                button.setBackground(
                    new Color(115, 75, 185)
                );
            }

            public void mouseExited(MouseEvent e) {
                button.setBackground(color);
            }
        });

        return button;
    }

    // Countdown timer
    private void startTimer() {

        countdown = new Timer(1000, e -> {

            timeLeft--;

            int minutes = timeLeft / 60;
            int seconds = timeLeft % 60;

            timerLabel.setText(
                String.format("%02d:%02d", minutes, seconds)
            );

            if (timeLeft <= 10) {
                timerLabel.setForeground(Color.RED);
            }

            if (timeLeft <= 0) {
                countdown.stop();
                showGameOver();
            }
        });

        countdown.start();
    }

    private void configureChallenge(int index) {
        challengeIndex = index;
        levelLabel.setText(String.format(
            "LEVEL %02d / %02d",
            challengeIndex + 1,
            answers.length
        ));
        puzzleTitle.setText(puzzleTitles[challengeIndex]);
        subtitle.setText(puzzleSubtitles[challengeIndex]);
        riddle.setText(puzzleRiddles[challengeIndex]);
        answerField.setText("");
        messageLabel.setForeground(GOLD);
        messageLabel.setText("Think carefully... time is precious!");
        answerField.requestFocusInWindow();

        timeLeft = 60;
        timerLabel.setForeground(new Color(255, 105, 180));
        timerLabel.setText("01:00");
    }

    // Check the player's answer
    private void checkAnswer() {

        String answer = answerField.getText()
            .trim()
            .toLowerCase();

        if (answer.isEmpty()) {
            messageLabel.setText("The mystery awaits your answer...");
            return;
        }

        if (answer.equals(answers[challengeIndex])) {

            if (challengeIndex < answers.length - 1) {
                configureChallenge(challengeIndex + 1);
                messageLabel.setText(
                    "Correct! The next seal has awakened..."
                );
            } else {
                if (countdown != null) {
                    countdown.stop();
                }

                showFinalPuzzle();
            }

        } else {

            messageLabel.setText(
                "Incorrect! The door remains locked. Try again."
            );

            messageLabel.setForeground(
                new Color(255, 110, 130)
            );

            answerField.setText("");
        }
    }

    // Custom mysterious hint window
    private void showHintPanel() {

        JDialog hintDialog = new JDialog(this, true);
        hintDialog.setUndecorated(true);
        hintDialog.setSize(540, 340);
        hintDialog.setLocationRelativeTo(this);

        JPanel panel = new JPanel() {

            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                g2.setColor(new Color(8, 7, 27, 250));
                g2.fillRoundRect(
                    0, 0, getWidth(), getHeight(), 35, 35
                );

                g2.setStroke(new BasicStroke(3));
                g2.setColor(GOLD);
                g2.drawRoundRect(
                    2, 2, getWidth() - 4, getHeight() - 4,
                    35, 35
                );

                g2.dispose();
            }
        };

        panel.setOpaque(false);
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));

        panel.setBorder(
            BorderFactory.createEmptyBorder(
                28, 25, 25, 25
            )
        );

        JLabel symbol = new JLabel("✦  ?");
        symbol.setFont(new Font("Serif", Font.BOLD, 43));
        symbol.setForeground(GOLD);
        symbol.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel heading = new JLabel(
            "A WHISPER FROM THE SHADOWS"
        );
        heading.setFont(new Font("Serif", Font.BOLD, 20));
        heading.setForeground(new Color(210, 170, 255));
        heading.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel divider = new JLabel(
            "━━━━━━━━━━━━━━━━━━━━━━━━"
        );
        divider.setForeground(PURPLE);
        divider.setAlignmentX(Component.CENTER_ALIGNMENT);

        JLabel clue = new JLabel(
            "<html><center>" +
            hintTexts[challengeIndex] +
            "</center></html>"
        );
        clue.setFont(new Font("Serif", Font.ITALIC, 18));
        clue.setForeground(GOLD);
        clue.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton closeButton = createButton(
            "I UNDERSTAND", new Color(85, 50, 140)
        );
        closeButton.setAlignmentX(Component.CENTER_ALIGNMENT);
        closeButton.setMaximumSize(new Dimension(190, 42));
        closeButton.setPreferredSize(new Dimension(190, 42));

        panel.add(symbol);
        panel.add(Box.createVerticalStrut(8));
        panel.add(heading);
        panel.add(Box.createVerticalStrut(12));
        panel.add(divider);
        panel.add(Box.createVerticalStrut(35));
        panel.add(clue);
        panel.add(Box.createVerticalStrut(40));
        panel.add(closeButton);

        hintDialog.add(panel);

        closeButton.addActionListener(e -> hintDialog.dispose());

        hintDialog.setVisible(true);

    }

    // Glow animation for the game interface
    private void startGlowAnimation() {

        glowTimer = new Timer(70, e -> {

            glow += 0.08f;

            if (glow > 6.28f) {
                glow = 0;
            }

            repaint();
        });

        glowTimer.start();
    }

    private void showFinalPuzzle() {
        timeLeft = 90;
        timerLabel = new JLabel("01:30");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 20));
        timerLabel.setForeground(new Color(255, 105, 180));
        timerLabel.setBounds(810, 25, 100, 35);

        BackgroundPanel finalPanel = new BackgroundPanel();
        finalPanel.setLayout(null);

        JLabel heading = new JLabel("THE EXIT CODE");
        heading.setFont(new Font("Serif", Font.BOLD, 42));
        heading.setForeground(Color.WHITE);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBounds(150, 90, 700, 60);
        finalPanel.add(heading);

        JLabel subtitle = new JLabel("One last sequence stands between you and freedom.");
        subtitle.setFont(new Font("Serif", Font.ITALIC, 18));
        subtitle.setForeground(new Color(220, 215, 240));
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        subtitle.setBounds(150, 155, 700, 35);
        finalPanel.add(subtitle);

        JPanel timerPanel = new JPanel(null);
        timerPanel.setBackground(new Color(25, 22, 55, 225));
        timerPanel.setBorder(BorderFactory.createLineBorder(new Color(130, 100, 190), 1));
        timerPanel.setBounds(370, 210, 260, 55);
        JLabel timeText = new JLabel("TIME REMAINING");
        timeText.setForeground(Color.LIGHT_GRAY);
        timeText.setFont(new Font("Arial", Font.BOLD, 11));
        timeText.setBounds(18, 14, 125, 25);
        timerPanel.add(timeText);
        timerLabel.setBounds(155, 10, 90, 35);
        timerPanel.add(timerLabel);
        finalPanel.add(timerPanel);

        JPanel puzzleCard = new JPanel(null);
        puzzleCard.setBackground(new Color(15, 17, 43, 235));
        puzzleCard.setBorder(BorderFactory.createLineBorder(new Color(145, 115, 210), 2));
        puzzleCard.setBounds(155, 300, 690, 180);
        finalPanel.add(puzzleCard);

        JLabel sequence = new JLabel("3     6     12     24     ?");
        sequence.setFont(new Font("Serif", Font.BOLD, 38));
        sequence.setForeground(GOLD);
        sequence.setHorizontalAlignment(SwingConstants.CENTER);
        sequence.setBounds(35, 25, 620, 60);
        puzzleCard.add(sequence);

        JLabel instruction = new JLabel("Enter the next number in the sequence.");
        instruction.setFont(new Font("Serif", Font.PLAIN, 20));
        instruction.setForeground(Color.WHITE);
        instruction.setHorizontalAlignment(SwingConstants.CENTER);
        instruction.setBounds(35, 100, 620, 40);
        puzzleCard.add(instruction);

        JTextField codeField = new JTextField();
        codeField.setFont(new Font("Arial", Font.BOLD, 22));
        codeField.setHorizontalAlignment(JTextField.CENTER);
        codeField.setForeground(Color.WHITE);
        codeField.setCaretColor(Color.WHITE);
        codeField.setBackground(new Color(9, 12, 30));
        codeField.setBorder(BorderFactory.createLineBorder(new Color(120, 145, 220), 2));
        codeField.setBounds(320, 505, 360, 48);
        finalPanel.add(codeField);

        JLabel status = new JLabel("The final lock is waiting...");
        status.setFont(new Font("Serif", Font.ITALIC, 14));
        status.setForeground(GOLD);
        status.setHorizontalAlignment(SwingConstants.CENTER);
        status.setBounds(250, 615, 500, 25);
        finalPanel.add(status);

        JButton submitButton = createButton("SUBMIT CODE", PURPLE);
        submitButton.setBounds(320, 565, 170, 42);
        finalPanel.add(submitButton);

        JButton hintButton = createButton("GET A HINT", new Color(45, 65, 105));
        hintButton.setBounds(510, 565, 170, 42);
        finalPanel.add(hintButton);

        Runnable submitCode = () -> {
            String code = codeField.getText().trim();
            if (code.equals("48")) {
                if (countdown != null) {
                    countdown.stop();
                }
                if (glowTimer != null) {
                    glowTimer.stop();
                }
                showVictoryScreen();
            } else {
                status.setText(code.isEmpty()
                    ? "Enter a number to test the sequence."
                    : "That code is incorrect. Look for the pattern.");
                status.setForeground(new Color(255, 110, 130));
                codeField.setText("");
            }
        };
        submitButton.addActionListener(e -> submitCode.run());
        codeField.addActionListener(e -> submitCode.run());
        hintButton.addActionListener(e -> JOptionPane.showMessageDialog(
            this,
            "Each number is twice the one before it.",
            "A clue from the shadows",
            JOptionPane.INFORMATION_MESSAGE
        ));

        getContentPane().removeAll();
        getContentPane().add(finalPanel);
        revalidate();
        repaint();
        codeField.requestFocusInWindow();
        if (countdown != null) {
            countdown.start();
        }
    }

    // Victory screen
    private void showVictoryScreen() {

        getContentPane().removeAll();

        JPanel victoryPanel = new JPanel() {

            protected void paintComponent(Graphics g) {

                super.paintComponent(g);

                Graphics2D g2 = (Graphics2D) g.create();

                g2.setRenderingHint(
                    RenderingHints.KEY_ANTIALIASING,
                    RenderingHints.VALUE_ANTIALIAS_ON
                );

                GradientPaint gradient = new GradientPaint(
                    0, 0, new Color(8, 5, 25),
                    getWidth(), getHeight(),
                    new Color(45, 20, 75)
                );

                g2.setPaint(gradient);
                g2.fillRect(
                    0, 0, getWidth(), getHeight()
                );

                // Golden glowing circles
                for (int i = 0; i < 20; i++) {

                    int x = (i * 73) % getWidth();
                    int y = (i * 47) % getHeight();

                    g2.setColor(
                        new Color(255, 190, 75, 65)
                    );

                    g2.fillOval(x, y, 8, 8);
                }

                g2.dispose();
            }
        };

        victoryPanel.setLayout(null);

        JLabel star = new JLabel("✦");
        star.setFont(new Font("Serif", Font.BOLD, 90));
        star.setForeground(GOLD);
        star.setHorizontalAlignment(SwingConstants.CENTER);
        star.setBounds(350, 45, 300, 100);
        victoryPanel.add(star);

        JLabel heading = new JLabel("ACCESS GRANTED!");
        heading.setFont(new Font("Serif", Font.BOLD, 46));
        heading.setForeground(GOLD);
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBounds(150, 165, 700, 65);
        victoryPanel.add(heading);

        JLabel subtitle = new JLabel(
            "THE FINAL SEQUENCE IS SOLVED"
        );
        subtitle.setFont(new Font("Arial", Font.BOLD, 17));
        subtitle.setForeground(Color.WHITE);
        subtitle.setHorizontalAlignment(SwingConstants.CENTER);
        subtitle.setBounds(180, 245, 640, 35);
        victoryPanel.add(subtitle);

        JLabel message = new JLabel(
            "<html><center>" +
            "Well done, " + playerName + "!<br><br>" +
            "You solved the exit code and escaped the manor.<br>" +
            "The six riddles and final sequence are complete." +
            "</center></html>"
        );

        message.setFont(new Font("Serif", Font.PLAIN, 20));
        message.setForeground(new Color(225, 215, 245));
        message.setHorizontalAlignment(SwingConstants.CENTER);
        message.setBounds(200, 310, 600, 110);
        victoryPanel.add(message);

        JButton titleButton = createButton(
            "RETURN TO TITLE", new Color(75, 50, 125)
        );
        titleButton.setBounds(375, 465, 250, 50);
        victoryPanel.add(titleButton);

        titleButton.addActionListener(e -> {

            dispose();
            new WelcomeScreen();
        });

        getContentPane().add(victoryPanel);

        revalidate();
        repaint();
    }

    // Game over screen
    private void showGameOver() {

        if (glowTimer != null) {
            glowTimer.stop();
        }

        JPanel gameOver = new JPanel();
        gameOver.setBackground(new Color(12, 5, 22));
        gameOver.setLayout(null);

        JLabel heading = new JLabel("TIME HAS RUN OUT");
        heading.setFont(new Font("Serif", Font.BOLD, 42));
        heading.setForeground(new Color(255, 90, 110));
        heading.setHorizontalAlignment(SwingConstants.CENTER);
        heading.setBounds(150, 180, 700, 60);
        gameOver.add(heading);

        JLabel message = new JLabel(
            "The manor's clues have faded. Your escape attempt ends here..."
        );
        message.setFont(new Font("Serif", Font.ITALIC, 18));
        message.setForeground(Color.WHITE);
        message.setHorizontalAlignment(SwingConstants.CENTER);
        message.setBounds(150, 260, 700, 40);
        gameOver.add(message);

        JButton retryButton = createButton(
            "TRY AGAIN", new Color(100, 45, 75)
        );
        retryButton.setBounds(375, 360, 250, 50);
        gameOver.add(retryButton);

        retryButton.addActionListener(e -> {

            dispose();
            new WelcomeScreen();
        });

        getContentPane().removeAll();
        getContentPane().add(gameOver);

        revalidate();
        repaint();
    }

    // Mansion background image
    private class BackgroundPanel extends JPanel {

        private Image backgroundImage;

        BackgroundPanel() {
            java.io.File file = findAsset();
            if (file != null && file.exists()) {
                backgroundImage =
                    new ImageIcon(file.getAbsolutePath()).getImage();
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
                    new java.io.File(codeLocation, "assets/mansion.png");
                if (projectAsset.exists()) {
                    return projectAsset;
                }
            } catch (Exception ex) {
                // The caller will use the fallback gradient background.
            }

            return workingDirectoryAsset;
        }

        protected void paintComponent(Graphics g) {

            super.paintComponent(g);

            Graphics2D g2 = (Graphics2D) g.create();

            if (backgroundImage != null) {

                g2.drawImage(
                    backgroundImage,
                    0, 0, getWidth(), getHeight(),
                    this
                );

            } else {

                g2.setPaint(
                    new GradientPaint(
                        0, 0, new Color(8, 8, 25),
                        getWidth(), getHeight(),
                        new Color(35, 20, 65)
                    )
                );

                g2.fillRect(
                    0, 0, getWidth(), getHeight()
                );
            }

            // Dark overlay so text remains readable
            g2.setColor(new Color(5, 5, 20, 105));
            g2.fillRect(
                0, 0, getWidth(), getHeight()
            );

            g2.dispose();
        }
    }
}
