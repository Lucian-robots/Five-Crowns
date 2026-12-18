import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class driver {
    
    public static final String ANSI_UNDERLINE = "\u001B[4m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String ANSI_RESET = "\u001B[0m";

    public static ArrayList<cards> deck = new ArrayList<>();
    public static ArrayList<cards> playerHand = new ArrayList<>();
    public static ArrayList<cards> comHand = new ArrayList<>();
    public static ArrayList<cards> discard = new ArrayList<>();

    public static int currentNum = 3;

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
    
    public static void discardPile(String player, int index) {
        if (player.equals("Player")) {
            discard.add(playerHand.remove(index));
        } 
        else {
            discard.add(comHand.remove(index));
        }
    }
    public static void dealCards(int numDeal) {
        for (int i = 0; i < numDeal; i++) {
            playerHand.add(deck.remove(0));
            comHand.add(deck.remove(0));
        }
    }
    public static void drawCard(String player) {
        if (player.equals("Player")) {
            playerHand.add(deck.remove(0));
        }
        else {
            comHand.add(deck.remove(0));
        }
    }

    public static void gameDriver() {
        dealCards(currentNum);
        System.out.println("Welcome to five crowns!");
    }


    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        makeDeck();
        // System.out.println(deck);
        gameDriver();
        discard.add(deck.remove(0));
        int choice;

        while (currentNum < 14) {
            System.out.println("Your hand is: " + playerHand);
            System.out.println(ANSI_UNDERLINE+"The top card of the discard pile is: " + discard.get(discard.size()-1) + ANSI_RESET);
            System.out.println("Pick up from deck or draw the top discard pile card? 1. Draw from pile, 2. Draw discard pile card, 3. Check hand");
            choice = scanner.nextInt();
            if (choice == 1) {
                drawCard("Player");
            }
            else if (choice == 2) {

            }
            else if (choice == 3) {

            }
            else {
                System.out.println("Invalid input"); 
            }
            if (choice <= 2) { 
                System.out.println("You must discard a card: " + playerHand + " 1-" + playerHand.size());


                // this ALWAYS needs to run btw
                currentNum++;
            }
            else {
                //nothing happens bc they checked their hand 
            }
        }
    }
    
} 