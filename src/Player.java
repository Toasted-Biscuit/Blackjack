import java.util.ArrayList;
import java.util.List;

public class Player {
    private List<Card> hand;
    private int wins;
    private int losses;
    private String name;

    public Player() {
        this.hand = new ArrayList<Card>();
        this.wins = 0;
        this.losses = 0;
        this.name = "Anonymous";
    }
    
    public Player(String name) {
        this.hand = new ArrayList<Card>();
        this.wins = 0;
        this.losses = 0;
        this.name = name;
    }

    public void take(Card card) {
        this.hand.add(card);
    }

    public List<Card> fold() {
        List<Card> folded = this.hand;
        this.hand = new ArrayList<Card>();
        return folded;
    }

    public int getScore() {
        return 0;
    }

    public List<Card> getHand() {
        List<Card> hand = new ArrayList<Card>();
        for (int i = 0; i < this.hand.size(); i++) {
            hand.add(this.hand.get(i));
        }
        return hand;
    }

    public String getName() {
        return this.name;
    }

    public int getWins() {
        return this.wins;
    }

    public int getLosses() {
        return this.losses;
    }

    public String toString() {
        String s = name + "   Wins: " + wins +"   Losses: " + losses + "\n";
        s += "Hand:\n";
        for (int i = 0; i < hand.size(); i++) {
            s += hand.get(i) + "\n";
        }
        return s;
    }

    public void increaseWins() {
        wins++;
    }

    public void increaseLosses() {
        losses++;
    }
}