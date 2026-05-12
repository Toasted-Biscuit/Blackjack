public class CardTest {
    public static void main(String[] args) {
        Card c = new Card(4, 3);
        Card c2 = new Card(11, 1);
        System.out.println(c);
        System.out.println(c2);

        System.out.println(c.equals(c2));
        System.out.println(c.compareTo(c2));
        System.out.println(c2.getRank());
        System.out.println(c.getSuit());

        Card[] deck = new Card[52];
        int index = 0;
        for (int suit = 0; suit <= 3; suit++) {
            for (int rank = 1; rank <= 13; rank++) {
                deck[index] = new Card(rank, suit);
                index++;
            }
        }
        Card.printDeck(deck);
    }
}