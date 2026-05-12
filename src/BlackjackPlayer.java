public class BlackjackPlayer extends Player {
    
    public BlackjackPlayer(String name) {
        super(name);
    }

    @Override
    public int getScore() {
        int score = 0;
        boolean hasAce = false;
        for (Card card : getHand()) {
            int value = Math.min(card.getRank(), 10);
            score += value;
            if (value == 1) {
                hasAce = true;
            }
        }
        if (score <= 11 && hasAce) {
            score += 10;
        }
        return score;
    }
}