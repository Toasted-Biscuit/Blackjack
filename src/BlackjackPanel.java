import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.Graphics;
import java.util.List;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.ArrayList;

import javax.imageio.ImageIO;
import javax.swing.JPanel;

public class BlackjackPanel extends JPanel implements KeyListener {

    BlackjackPlayer p1;
    BlackjackPlayer dealer;
    Deck deck;
    List<Card> discard;
    char userInput;
    String state;
    String statusMessage;
    String p1ScoreDisplay;
    String dealerScoreDisplay;
    int dealerScore;
    int fps = 10;
    int winStatus; //  0 = Tie,  1 = Win,  2 = Loss

    public BlackjackPanel(int width, int height) {
        setPreferredSize(new Dimension(width, height));
        setBackground(new Color(51, 101, 77));
        userInput = 0; // Default 'No input' value
        state = "READY"; // State machine initial state
        statusMessage = ""; // Default status message to display
        p1ScoreDisplay = "";
        dealerScoreDisplay = "";
        dealerScore = 0;
        winStatus = 0;

        p1 = new BlackjackPlayer("Player 1");
        dealer = new BlackjackPlayer("Dealer");
        discard = new ArrayList<Card>();
        deck = new Deck();
        deck.shuffle();
        addKeyListener(this);
    }

    public void paintComponent(Graphics g) {
        super.paintComponent(g);
        BufferedImage background;
        try {
            background = ImageIO.read(new File("images\\CasinoBackground.jpg"));
        } catch (Exception e) {
            background = null;
            System.out.println(e);
        }
        g.drawImage(background,0 ,0, getSize().width, getSize().height, null);

        // Player Card Display
        int p1CardX = getWidth() / 8;
        int p1CardY = getHeight() - 250;
        for (int i = 0; i < p1.getHand().size(); i++) {
            BufferedImage ImageObject = p1.getHand().get(i).getFace();
            g.drawImage(ImageObject, p1CardX, p1CardY, 128, 186, null);
            p1CardX += 50;
        }

        // Dealer Card Display
        int dealerCardX = getWidth() / 8;
        int dealerCardY = getHeight() / 12;
        for (int i = 0; i < dealer.getHand().size(); i++) {
            BufferedImage ImageObject;
            if (state.equals("PLAYER1") && i == 0) {
                ImageObject = Card.getBack();
            } else {
                ImageObject = dealer.getHand().get(i).getFace();
            }
            g.drawImage(ImageObject, dealerCardX, dealerCardY, 128, 186, null);
            dealerCardX += 50;
        }

        // Status Message
        g.setFont(new Font("Arial", Font.BOLD, 24));
        g.setColor(Color.WHITE);
        int messageX = getWidth() / 4;
        int messageY = getHeight() / 2;
        g.drawString(statusMessage, messageX, messageY);

        // Display Scores
        int scoreX = getWidth() - getWidth() / 6;
        int scoreY = getHeight() - getHeight() / 4;
        g.drawString("" + p1.getScore(), scoreX, scoreY); // Player Score
        scoreY = getHeight() / 4;
        g.drawString("" + dealerScore, scoreX, scoreY); //Dealer Score

        // Display Wins and Losses
        int winsX = getWidth() / 6;
        int lossesX = getWidth() - getWidth() / 3;
        int winLossY = getHeight() - getHeight() / 25;
        g.drawString("Wins: " + p1.getWins(), winsX, winLossY);
        g.drawString("Losses: " + p1.getLosses(), lossesX, winLossY);
    }

    public void run() {
        while (true) {
            update();  // implement state machine in update
            repaint();
            delay(1000 / fps);
        }
    }

    public void update() {
        if (state.equals("READY")) {
            // do nothing - waiting on the user
            statusMessage = "Press \"D\" to deal";
            if (userInput == 'd') {
                state = "DEALING";
                userInput = 0;
                statusMessage = "";
            }
        } else if (state.equals("DEALING")) {
            p1.take(deck.deal());
            p1.take(deck.deal());
            dealer.take(deck.deal());
            dealer.take(deck.deal());
            BlackjackPlayer tempScoreGetter = new BlackjackPlayer("");
            tempScoreGetter.take(dealer.getHand().get(1));
            dealerScore = tempScoreGetter.getScore(); // Shows the score of only the face up card
            state = "PLAYER1"; // Automatic transition to next state
        } else if (state.equals("PLAYER1")) {
            statusMessage = "Press \"H\" to hit or press \"S\" to stand";
            if (userInput == 'h') {
                p1.take(deck.deal());
                userInput = 0;
            } else if (userInput == 's') {
                userInput = 0;
                state = "DEALER";
            }
            if (p1.getScore() > 21) {
                state = "DEALER";
            }
        } else if (state.equals("DEALER")) {
            dealerScore = dealer.getScore();
            if (dealer.getScore() < 17) {
                dealer.take(deck.deal());
            } else {
                state = "SHOW";
            }
        } else if (state.equals("SHOW")) {
            if (p1.getScore() > 21 && dealer.getScore() > 21) {
                statusMessage = "You both busted, its a TIE!";
            } else if (p1.getScore() > 21) {
                statusMessage = "You busted, You LOSE!";
                winStatus = 2; // Loss
            } else if (dealer.getScore() > 21) {
                statusMessage = "Dealer Busted, You WIN!";
                winStatus = 1; // Win
            } else if (p1.getScore() == dealer.getScore()) {
                statusMessage = "It is a TIE!";
            } else if (p1.getScore() > dealer.getScore()) {
                statusMessage = "You WIN!";
                winStatus = 1; // Win
            } else if (dealer.getScore() > p1.getScore()) {
                statusMessage = "Dealer wins, you LOSE!";
                winStatus = 2; // Loss
            }
            statusMessage += " Press \"R\" to play again";
            if (userInput == 'r') {
                userInput = 0;
                state = "FOLD";
            }
        } else if (state.equals("FOLD")) {
            discard.addAll(p1.fold());
            discard.addAll(dealer.fold());
            dealerScore = 0;
            if (winStatus == 1) { // If player won
                p1.increaseWins();
            } else if (winStatus == 2) { // If player lost
                p1.increaseLosses();
            }
            if (deck.getCardsLeft() < 15) {
                deck.returnToDeck(discard);
                discard = new ArrayList<Card>();
                deck.shuffle();
            }
            winStatus = 0;
            state = "READY";
        } else {
            throw new RuntimeException("Undefined state: " + state);
        }
    }

    public void delay(int n) {
        try {
            Thread.sleep(n);
        } catch (InterruptedException ex) {
            Thread.currentThread().interrupt();
        }
    }

    @Override
    public void keyTyped(KeyEvent e) {
        userInput = e.getKeyChar();
    }

    @Override
    public void keyPressed(KeyEvent e) {
        // Unused
    }

    @Override
    public void keyReleased(KeyEvent e) {
        // Unused
    }
}