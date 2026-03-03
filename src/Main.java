import javax.swing.ImageIcon;
import javax.swing.SwingUtilities;
import java.io.File;

public class Main {

    public static void main(String[] args) {
        // Ejemplo de uso para inicializar la mano del jugador
        Player player = new Player("Jugador 1");

        // Simula una mano de cartas, cargando las imágenes directamente
        player.addCard(new Card(Card.Suit.SPADES, Card.Rank.TEN, loadImageIcon("ten_of_spades.JPG")));
        player.addCard(new Card(Card.Suit.SPADES, Card.Rank.JACK, loadImageIcon("jack_of_spades.JPG")));
        player.addCard(new Card(Card.Suit.SPADES, Card.Rank.QUEEN, loadImageIcon("queen_of_spades.JPG")));
        player.addCard(new Card(Card.Suit.SPADES, Card.Rank.KING, loadImageIcon("king_of_spades.JPG")));
        player.addCard(new Card(Card.Suit.HEARTS, Card.Rank.FIVE, loadImageIcon("five_of_hearts.JPG")));
        player.addCard(new Card(Card.Suit.CLUBS, Card.Rank.EIGHT, loadImageIcon("eight_of_clubs.JPG")));
        player.addCard(new Card(Card.Suit.DIAMONDS, Card.Rank.ACE, loadImageIcon("ace_of_diamonds.JPG")));
        
        // Inicia la interfaz gráfica en el hilo de eventos de Swing
        SwingUtilities.invokeLater(() -> new GameGUI(player));
    }

    private static ImageIcon loadImageIcon(String fileName) {
        // La ruta absoluta de tu proyecto (reemplaza esto con la ruta que copiaste)
        String projectPath = "C:\\Users\\Janus\\Desktop\\JuegoDeCartas_Final"; 
        
        // Carga la imagen desde la ruta completa
        String path = projectPath + File.separator + "resources" + File.separator + "images" + File.separator + fileName;
        File file = new File(path);

        if (file.exists()) {
            return new ImageIcon(file.getAbsolutePath());
        } else {
            System.err.println("Advertencia: Imagen no encontrada en " + path);
            return null;
        }
    }
}