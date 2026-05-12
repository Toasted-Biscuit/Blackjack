import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import java.util.Arrays;
import javax.imageio.ImageIO;

public class Card {

    private static final String[] RANKS = {null, "Ace","2", "3","4", "5", "6", "7", "8", "9", "10", "Jack", "Queen", "King"};
    private static final String[] SUITS = {"Clubs", "Diamonds","Hearts", "Spades"};

    private final int rank;
    private final int suit;
    private BufferedImage face;
    private static BufferedImage back;

    static {
        String filename = "images/back01.png";
        try {
            back = ImageIO.read(new File(filename));
        } catch (IOException e) {
            back = null;
            System.err.println(e + " file: " + filename);
        }
    }

    public Card(int rank, int suit) {
        if (rank < 1 || rank > 13) {
            throw new IllegalArgumentException("Invalid rank: " + rank);
        }
        if (suit < 0 || suit > 3) {
            throw new IllegalArgumentException("Invalid rank: " + suit);
        }
        this.rank = rank;
        this.suit = suit;

        int cardNum = (this.rank * 4 - 4) + (this.suit + 1);
        String filename = String.format("images/card%02d.png", cardNum);
        try {
            this.face = ImageIO.read(new File(filename));
        } catch (IOException e) {
            this.face = null;
            System.err.println(e + " file: " + filename);
        }
    }

    public String toString() {
        return RANKS[this.rank] + " of " + SUITS[this.suit];
    }

    public boolean equals(Card that) {
        return this.rank == that.rank && this.suit == that.suit;
    }

    public int compareTo(Card other) {
        int thisNum = this.rank * 4 + this.suit;
        int otherNum = other.rank * 4 + other.suit;
        return thisNum - otherNum;
    }

    public int getRank() {
        return this.rank;
    }

    public int getSuit() {
        return this.suit;
    }

    public static void printDeck(Card[] cards) {
        System.out.println(Arrays.toString(cards));
    }

    public BufferedImage getFace() {
        return this.face;
    }

    public static BufferedImage getBack() {
        return back;
    }
}