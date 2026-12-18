import java.util.ArrayList;
import java.util.Collections;

public class driver {
    
    public static final String ANSI_UNDERLINE = "\u001B[4m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String ANSI_RESET = "\u001B[0m";

    public static ArrayList<cards> deck = new ArrayList<>();
    public static void makeDeck() {
        for (int i = 2; i <= 12; i++) {
            for (int z = 0; z < 2; z++) {
                // stars, hearts, spades, clubs, and diamonds
                cards c1 = new cards("Heart", i);
                cards c2 = new cards("Spade", i);
                cards c3 = new cards("Club", i);
                cards c4 = new cards("Diamond", i);
                cards c5 = new cards("Star", i);
                deck.add(c1);
                deck.add(c2);
                deck.add(c3);
                deck.add(c4);
                deck.add(c5);
            }
        }
        for (int i = 0; i < 6; i++) {
            cards c1 = new cards("Joker", 0);
            deck.add(c1);
        }
        Collections.shuffle(deck);
    }
    
    public static void discardPile() {
        
    }

    public static void gameDriver() {

    }

    public static void main(String[] args) {
        makeDeck();
        System.out.println(deck);
    }
    
} 