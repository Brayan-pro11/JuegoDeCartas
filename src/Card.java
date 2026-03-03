import javax.swing.ImageIcon;

public class Card {

    public enum Suit {
        SPADES, HEARTS, DIAMONDS, CLUBS
    }

    public enum Rank {
        ACE, TWO, THREE, FOUR, FIVE, SIX, SEVEN, EIGHT, NINE, TEN, JACK, QUEEN, KING
    }

    private final Suit suit;
    private final Rank rank;
    private ImageIcon imageIcon;

    public Card(Suit suit, Rank rank, ImageIcon imageIcon) {
        this.suit = suit;
        this.rank = rank;
        this.imageIcon = imageIcon;
    }

    public Suit getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    public ImageIcon getImageIcon() {
        return imageIcon;
    }

    @Override
    public String toString() {
        return rank + " of " + suit;
    }
}