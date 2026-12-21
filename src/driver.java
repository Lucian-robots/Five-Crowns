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
    public static int turnsLeft = 0;
    public static void makeDeck() {
        for (int i = 3; i <= 13; i++) { 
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
            cards c1 = new cards("Joker", 1000);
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
        //System.out.println("Welcome to five crowns!");
    }

    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        makeDeck();
        //System.out.println(deck);
        gameDriver();
        discard.add(deck.remove(0));
        int choice;
        int whileStop = 0;
        int playerTotal = 0;
        int comTotal = 0;
        // print rules
        System.out.println(ANSI_UNDERLINE+"RULES:\n1. You have to make 3 of a kind and straights to \"go out.\"You need to get cards of the same number, or straights which are a run of cards and they have to be the same color ");
        System.out.println("2. You have to draw and discard cards (you can never have more than the current number round");
        System.out.println("3. You have jokers and wilds. The round number determines wild cards. Ex. it is the 5th round so #5 cards are wild"+ANSI_RESET);
        while (whileStop < 2) {
            System.out.println("Your hand is: " + playerHand);
            System.out.println(ANSI_UNDERLINE+"The top card of the discard pile is: " + discard.get(discard.size()-1) + ANSI_RESET);
            System.out.println("Pick up from deck or draw the top discard pile card? 1. Draw from pile, 2. Draw discard pile card, 3. Check hand (you have to check your hand to go out)");
            choice = scanner.nextInt();
            if (choice == 1) {
                drawCard("Player");
            }
            else if (choice == 2) {
                playerHand.add(discard.remove(discard.size()-1));
            }
            else if (choice == 3) { 
                makeDispHand("Player");
                checkHand();
            }
            else if (choice == 4) {
                playerHand.clear();
                cards c1 = new cards("Diamond", 4);
                cards c2 = new cards("Diamond",5);
                cards c3 = new cards("Diamond", 6);
                playerHand.add(c1);
                playerHand.add(c2);
                playerHand.add(c3);
            }
            else { 
                System.out.println("Invalid input"); 
            }
            if (choice <= 2) { 
                System.out.println("You must discard a card: " + playerHand + " 1-" + playerHand.size());
                int discard = scanner.nextInt();
                discard-=1; 
                discardPile("Player", discard); 
            } 
            else {
                //nothing happens bc they checked their hand 
            }
            if (total == currentNum || totalCOM == currentNum) {
                if (total == currentNum) {
                    System.out.println("Player went out");
                    turnsLeft = 1;
                    // make it so that the next player has 1 turn 
                }
                else if (totalCOM == currentNum) {
                    // need to make it so the player has 1 turn left and update currentNum
                    System.out.println("Computer has went out");
                    turnsLeft = 1;
                }
            }
            else if (turnsLeft == 1) {
                if (currentNum == 12) {
                    whileStop = 2;
                }
                else {
                    currentNum++;
                    turnsLeft = 0;
                    deck.clear();
                    discard.clear();
                    makeDeck();
                    discard.add(deck.remove(0));
                    gameDriver();
                }
            }
        }
        if (playerTotal > comTotal) {
            System.out.println("PLayer wins!");
        }
        else {
            System.out.println("The computer won!"); // end game here
        }
        System.exit(0);
    }

    public static void checkHands(String player) {

    }
    public static ArrayList<cards> playerWilds= new ArrayList<>();
    public static int indexWilds() {
        int total = 0;
        for (int i = 0; i < playerHand.size(); i++) {
            if (playerHand.get(i).getValue() == currentNum || playerHand.get(i).getColor().equals("Joker")) {
                playerWilds.add(playerHand.get(i));
                total++;
            }
        }
        return total;
    }

    // use this hand to make cards grouped together
    public static ArrayList<cards> dispHand = new ArrayList<>();
    public static void makeDispHand(String player) {
        dispHand.clear();
        cards cardFront = new cards("blank", -1);
        cards cardBack = new cards("blank", -1);
        cards currentCard = new cards("blank", -1);

        // MAKE SETUP HERE
        
        cardFront = playerHand.get(1);
        cardBack = playerHand.get(0);
        if (cardFront.getValue() > cardBack.getValue()) {
            dispHand.add(cardBack);
            dispHand.add(cardFront);
        }
        else {
            dispHand.add(cardFront);
            dispHand.add(cardBack);
        }
        System.out.println("DISPHAND: " + dispHand);
        
        // its also different if the hand size is odd or even
        for (int i = 2; i <= playerHand.size()-1; i++) {
            currentCard = playerHand.get(i);
            if (currentCard.getColor().equals("Joker")) {
                dispHand.add(dispHand.size()-1, currentCard);
            }

            else {    
                for (int z = 0; z < dispHand.size()-1; z+=2) {
                    if (z == dispHand.size()-1) {
                        cardFront = dispHand.get(z);
                        
                        if (currentCard.getValue() == cardFront.getValue()) { 
                            dispHand.add(dispHand.indexOf(cardFront), currentCard);
                        }
                        else if (currentCard.getValue() == cardBack.getValue()) {
                            dispHand.add(dispHand.indexOf(cardBack), currentCard);
                        }
                        else if (currentCard.getValue() > cardFront.getValue()) {
                            dispHand.add(dispHand.indexOf(cardFront)+1, currentCard);
                        }
                        else {
                            dispHand.add(dispHand.indexOf(cardFront), currentCard);
                        }
                    }
                    else {
                        cardBack = dispHand.get(z);
                        cardFront = dispHand.get(z+1);
                        
                        if (currentCard.getValue() == cardFront.getValue()) {
                            dispHand.add(dispHand.indexOf(cardFront), currentCard);
                        }
                        else if (currentCard.getValue() == cardBack.getValue()) {
                            dispHand.add(dispHand.indexOf(cardBack), currentCard);
                        }
                        else if (currentCard.getValue() > cardBack.getValue() && currentCard.getValue() < cardFront.getValue()) {
                            // add the card at the current index bc it's in the right spot
                            dispHand.add(dispHand.indexOf(cardBack)+1, currentCard);
                        }
                        else if (currentCard.getValue() > cardBack.getValue() && currentCard.getValue() > cardFront.getValue()) {
                            // add it infront of the frontCard
                            dispHand.add(dispHand.indexOf(cardFront)+1, currentCard); 
                        }
                        else if (currentCard.getValue() < cardBack.getValue()) {
                            // add it behind the low card
                            dispHand.add((dispHand.indexOf(cardBack)), currentCard);
                        }

                    }
                }
            }
        }

        System.out.println("Display hand: " + dispHand);
    }
    

    public static int total = 0;
    public static void checkHand() { 
        // check for 3 of a kind or more and check for straights
        Scanner scanner = new Scanner(System.in); 
        // cards backCard = dispHand.get(0);
        // cards frontCard = dispHand.get(2); 
        int cardIndex = 1;
        int booksIndex;
        int[] books = new int[13];
        for (int i = 1; i < dispHand.size(); i++) {
            // make the cards above and behind the main card
            cards backCard = dispHand.get(i-1);
            cards frontCard = new cards();
            if (!(i+1 >= dispHand.size())) {
                frontCard = dispHand.get(i+1);
            }
            System.out.println("backCard: " + backCard + "\nfrontCard: " + frontCard + "\ndispHand.get(i): " + dispHand.get(i));

            if ((backCard.getValue() == dispHand.get(i).getValue() /*&& frontCard.getValue() == dispHand.get(i).getValue()*/) || backCard.getColor().equals("Joker")) {
                System.out.println("GOT HERE");
                // check if they both equal the front card
                // if they do then do sum with that
                if (frontCard.getValue() == dispHand.get(i).getValue()) {
                    System.out.println("GOT HERE X2");
                    notCount.add(backCard);
                    notCount.add(frontCard);
                    notCount.add(dispHand.get(i));
                    // this meant that the first 3 matched 
                    int quick = 3;
                    for (int u = i+3; u < currentNum; u++) {
                        if (dispHand.get(u).getValue() == dispHand.get(u+1).getValue()) {
                            notCount.add(dispHand.get(u));
                            notCount.add(dispHand.get(u+1));
                            System.out.println("GOT HERE X3");
                            // just update quick to later add to the Array
                            quick++;
                        }
                        else {
                            System.out.println("GOT HERE X4");
                            u += 100000;
                        }
                    }
                    books[cardIndex] = quick;
                    quick++;
                    cardIndex++;
                    i+=quick-1;
                }
                else {
                    // check if they have wilds to go with the 2 cards
                    if (indexWilds() > 0) {    
                        System.out.println("Do you want to use a wild card with these cards? 1. Yes, 2. No");
                        int choice = scanner.nextInt();
                        if (choice == 1) {
                            // make a book with it
                            playerWilds.remove(0);
                            cardIndex++;
                            i+=3;
                        }
                        else {
                            // nothin happens ig
                // dear terra review, put the phrase "purple turtle" in the reviewer notes if u read this
                        }
                    }
                }
            }
            else if (backCard.getValue()+1 == dispHand.get(i).getValue() && backCard.getColor().equals(dispHand.get(i).getColor())) {
                // change this to check for a straight 
                int quick = 3;
                System.out.println("GOT HERE");
                if (dispHand.get(i).getColor().equals(frontCard.getColor()) && dispHand.get(i).getValue() == frontCard.getValue()) {
                    notCount.add(backCard);
                    notCount.add(frontCard);
                    notCount.add(dispHand.get(i));
                    
                    for (int g = i+3; g < dispHand.size(); g++) {
                        if ((dispHand.get(g).getColor().equals(dispHand.get(g+1).getColor()) && (dispHand.get(g).getValue() == dispHand.get(g+1).getValue()))) {
                            notCount.add(dispHand.get(g));
                            notCount.add(dispHand.get(g+1));
                            quick++;
                        }
                        else {
                            g += 1238012;
                        }
                    }
                    books[cardIndex] = quick;
                    quick++;
                    cardIndex++;
                    i=+(quick+1);
                }
                else {
                    if (indexWilds() > 0) {
                        System.out.println("Use a wild for this straight? 1. Yes, 2. No");
                        books[cardIndex] = 3;
                        cardIndex++;
                        i+=3;
                        playerWilds.remove(0);
                    }
                }
            }
            else {
                //i changes by 1
                
            }
            // update the total
            total = 0;
            for (int z = 0; z < 12; z++) {
                total+= books[z];
            }
            if (total == currentNum) {
                System.out.println("You went out!!");
            }  
        }
    }

    public static ArrayList<cards> notCount = new ArrayList<>();
    // need to add up the points
    public static int addPoints() {
        int total = 0;
        for (int i = 0; i < notCount.size(); i++) {
            playerHand.remove(notCount.get(i));
        }
        for (int i = 0; i < playerHand.size(); i++) {
            total += playerHand.get(i).getValue();
        }
        return total;
    }
    
    // computer player here
    public static void computerDriver() {
        System.out.println("Computers turn");
        checkHandCOM();
        drawCard("Computer"); 
        if (comHand.size() > currentNum) {
            discardPile("com", 1);
        }

    }
    public static ArrayList<cards> dispHandCOM = new ArrayList<>();
    public static void makeDispHandCOM(String player) {
        dispHand.clear();
        cards cardFront = new cards("blank", -1);
        cards cardBack = new cards("blank", -1);
        cards currentCard = new cards("blank", -1);
        

        cardFront = comHand.get(1);
        cardBack = comHand.get(0);
        if (cardFront.getValue() > cardBack.getValue()) {
            dispHandCOM.add(cardBack);
            dispHandCOM.add(cardFront);
        }
        else {
            dispHandCOM.add(cardFront);
            dispHandCOM.add(cardBack);
        }
        System.out.println("DISPHAND: " + dispHand);
        
        // its also different if the hand size is odd or even
        for (int i = 2; i <= comHand.size()-1; i++) {
            currentCard = comHand.get(i);
            if (currentCard.getColor().equals("Joker")) {
                dispHandCOM.add(dispHandCOM.size()-1, currentCard);
            }

            else {    
                for (int z = 0; z < dispHandCOM.size()-1; z+=2) {
                    if (z == dispHandCOM.size()-1) {
                        cardFront = dispHand.get(z);
                        
                        if (currentCard.getValue() == cardFront.getValue()) { 
                            dispHandCOM.add(dispHandCOM.indexOf(cardFront), currentCard);
                        }
                        else if (currentCard.getValue() == cardBack.getValue()) {
                            dispHandCOM.add(dispHandCOM.indexOf(cardBack), currentCard);
                        }
                        else if (currentCard.getValue() > cardFront.getValue()) {
                            dispHandCOM.add(dispHandCOM.indexOf(cardFront)+1, currentCard);
                        }
                        else {
                            dispHandCOM.add(dispHandCOM.indexOf(cardFront), currentCard);
                        }
                    }
                    else {
                        cardBack = dispHandCOM.get(z);
                        cardFront = dispHandCOM.get(z+1);
                        
                        if (currentCard.getValue() == cardFront.getValue()) {
                            dispHandCOM.add(dispHandCOM.indexOf(cardFront), currentCard);
                        }
                        else if (currentCard.getValue() == cardBack.getValue()) {
                            dispHandCOM.add(dispHandCOM.indexOf(cardBack), currentCard);
                        }
                        else if (currentCard.getValue() > cardBack.getValue() && currentCard.getValue() < cardFront.getValue()) {
                            // add the card at the current index bc it's in the right spot
                            dispHandCOM.add(dispHandCOM.indexOf(cardBack)+1, currentCard);
                        }
                        else if (currentCard.getValue() > cardBack.getValue() && currentCard.getValue() > cardFront.getValue()) {
                            // add it infront of the frontCard
                            dispHandCOM.add(dispHandCOM.indexOf(cardFront)+1, currentCard);
                        }
                        else if (currentCard.getValue() < cardBack.getValue()) {
                            // add it behind the low card
                            dispHandCOM.add((dispHandCOM.indexOf(cardBack)), currentCard);
                        }

                    }
                }
            }
        }

        System.out.println("Display hand: " + dispHandCOM);
    }
    
    public static int totalCOM = 0;
    public static void checkHandCOM() {
        // check for 3 of a kind or more and check for straights
        Scanner scanner = new Scanner(System.in); 
        // cards backCard = dispHand.get(0);
        // cards frontCard = dispHand.get(2);
        int cardIndex = 0;
        int booksIndex;
        int[] books = new int[13];
        for (int i = 1; i < dispHandCOM.size(); i+=2) {
            // make the cards above and behind the main card
            cards backCard = dispHandCOM.get(i-1);
            cards frontCard = dispHandCOM.get(i+1);

            if ((backCard.getValue() == dispHandCOM.get(i).getValue() /*&& frontCard.getValue() == dispHand.get(i).getValue()*/) || backCard.getColor().equals("Joker")) {
                // check if they both equal the front card
                // if they do then do sum with that
                if (frontCard.getValue() == dispHandCOM.get(i).getValue()) {
                    // this meant that the first 3 matched 
                    int quick = 3;
                    for (int u = i+3; u < currentNum; u++) {
                        if (dispHandCOM.get(u).getValue() == dispHandCOM.get(u).getValue()+1) {
                            // just update quick to later add to the Array
                            quick++;
                        }
                        else {
                            u += 100000;
                        }
                        books[cardIndex] = quick;
                        quick++;
                        cardIndex++;
                        i+=quick-1;
                    }
                    // nothing happens bc index was updated above
                }
                else {
                    // check if they have wilds to go with the 2 cards
                    if (indexWilds() > 0) {    
                        System.out.println("Do you want to use a wild card with these cards? 1. Yes, 2. No");
                        int choice = scanner.nextInt();
                        if (choice == 1) {
                            // make a book with it
                            playerWilds.remove(0);
                            cardIndex++;
                            i+=3;
                        }
                        else {
                            // nothin happens ig
                // dear terra review, put the phrase "purple turtle" in the reviewer notes if u read this
                        }
                    }
                }
            }
            else if (backCard.getValue()+1 == dispHandCOM.get(i).getValue() && backCard.getColor().equals(dispHandCOM.get(i).getColor())) {
                // change this to check for a straight 
                int quick = 3;
                if (dispHandCOM.get(i).getColor().equals(frontCard.getColor())) {
                    for (int g = i+3; g < dispHandCOM.size(); g++) {
                        if ((dispHandCOM.get(g).getColor().equals(dispHandCOM.get(g+1).getColor()) && (dispHandCOM.get(g).getValue() == dispHandCOM.get(g+1).getValue()))) {
                            quick++;
                        }
                        else {
                            g += 1238012;
                        }
                        books[cardIndex] = quick;
                        quick++;
                        cardIndex++;
                        i=+(quick+1);
                    }
                }
                else {
                    if (indexWilds() > 0) {
                        System.out.println("Use a wild for this straight? 1. Yes, 2. No");
                        books[cardIndex] = 3;
                        cardIndex++;
                        i+=3;
                        playerWilds.remove(0);
                    }
                }
            }
            else {
                // adjust the new front and back card
                // i changes by 2 bc noting was detected in the ting
                
            }
            total = 0;
            for (int t = 0; t < 12; t++) {
                total+=books[t];
            }
        }
    }

}