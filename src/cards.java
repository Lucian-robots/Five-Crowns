public class cards {


    public static final String ANSI_UNDERLINE = "\u001B[4m";
    public static final String RED = "\u001B[31m";
    public static final String GREEN = "\u001B[32m";
    public static final String YELLOW = "\u001B[33m";
    public static final String BLUE = "\u001B[34m";
    public static final String ANSI_RESET = "\u001B[0m";
    
    public int cardValue;
    public String cardSuit;

    public cards(String tempColor, int tempValue) {
        cardValue = tempValue;
        cardSuit = tempColor;
    }
    // getters
    public int getValue() {
        return cardValue;
    }
    public String getColor() {
        return cardSuit;
    }

    @Override
    public String toString() {
        if (cardSuit.equals("Club")) {
            return GREEN + cardSuit + " " + ANSI_UNDERLINE + cardValue + ANSI_RESET;
        }
        else if (cardSuit.equals("Spade")) {
            return cardSuit + " " + ANSI_UNDERLINE + cardValue + ANSI_RESET;
        }
        else if (cardSuit.equals("Diamond")) {
            return BLUE + cardSuit + " " + ANSI_UNDERLINE + cardValue + ANSI_RESET;
        }
        else if (cardSuit.equals("Heart")) {
            return RED + cardSuit + " " + ANSI_UNDERLINE + cardValue + ANSI_RESET;
        }
        else if (cardSuit.equals("Star")) {
            return YELLOW + cardSuit + " " + ANSI_UNDERLINE + cardValue + ANSI_RESET;
        }
        else if (cardSuit.equals("Joker")) {
            return cardSuit; // + " " + cardValue;
        }
        else {
            return "ERROR: " + cardSuit; 
        }
    }
}
 