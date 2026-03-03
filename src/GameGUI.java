import javax.swing.*;
import java.awt.*;
import java.util.List;

public class GameGUI extends JFrame {

    private JPanel cardPanel;
    private JLabel scoreLabel;
    private Player player;

    public GameGUI(Player player) {
        this.player = player;

        // Configurar la ventana principal
        setTitle("Juego de Cartas");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(800, 600);
        setLayout(new BorderLayout());

        // Panel para mostrar las cartas
        cardPanel = new JPanel();
        cardPanel.setBackground(new Color(53, 101, 77)); // Color de fondo de mesa de juego
        add(cardPanel, BorderLayout.CENTER);

        // Panel inferior para el puntaje y el botón
        JPanel bottomPanel = new JPanel();
        bottomPanel.setLayout(new FlowLayout());

        scoreLabel = new JLabel("Puntaje: --");
        scoreLabel.setFont(new Font("Arial", Font.BOLD, 20));
        bottomPanel.add(scoreLabel);

        JButton calculateButton = new JButton("Calcular Puntaje");
        bottomPanel.add(calculateButton);

        add(bottomPanel, BorderLayout.SOUTH);

        // Acción del botón
        calculateButton.addActionListener(e -> {
            int score = calculateScore(player.getHand());
            scoreLabel.setText("Puntaje: " + score);
        });

        // Mostrar las cartas en la ventana
        displayCards();

        // Hacer la ventana visible
        setLocationRelativeTo(null);
        setVisible(true);
    }

    private void displayCards() {
        cardPanel.removeAll();
        List<Card> hand = player.getHand();
        for (Card card : hand) {
            ImageIcon imageIcon = card.getImageIcon();
            if (imageIcon != null) {
                // Redimensionar la imagen para que se vea bien
                Image scaledImage = imageIcon.getImage().getScaledInstance(100, 145, Image.SCALE_SMOOTH);
                ImageIcon scaledImageIcon = new ImageIcon(scaledImage);
                JLabel cardLabel = new JLabel(scaledImageIcon);
                cardPanel.add(cardLabel);
            }
        }
        cardPanel.revalidate();
        cardPanel.repaint();
    }

    private int calculateScore(List<Card> hand) {
        int totalScore = 0;
        for (Card card : hand) {
            switch (card.getRank()) {
                case ACE:
                case JACK:
                case QUEEN:
                case KING:
                    totalScore += 10;
                    break;
                case TWO:
                    totalScore += 2;
                    break;
                case THREE:
                    totalScore += 3;
                    break;
                case FOUR:
                    totalScore += 4;
                    break;
                case FIVE:
                    totalScore += 5;
                    break;
                case SIX:
                    totalScore += 6;
                    break;
                case SEVEN:
                    totalScore += 7;
                    break;
                case EIGHT:
                    totalScore += 8;
                    break;
                case NINE:
                    totalScore += 9;
                    break;
                case TEN:
                    totalScore += 10;
                    break;
            }
        }
        return totalScore;
    }
}