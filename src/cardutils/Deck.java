package cardutils;

import java.util.ArrayList;

public class Deck {
    public static final int MAX_SIZE = 52;
    private static final ArrayList<Card> protoDeck = new ArrayList<>();
    private final ArrayList<Card> theCards;

    static {
        for (Suit s : Suit.values()) {
            for (Rank r : Rank.values()) {
                protoDeck.add(new Card(r, s));
            }
        }
    }

    public Deck() {
        theCards = new ArrayList<Card>();
        fill();
    }

    public void fill() {
        theCards.clear();
        theCards.addAll(protoDeck);
    }

    public Card dealCard() {
        if (theCards.isEmpty()) {
            throw new IllegalStateException("Deck is empty. Cant deal card.");
        }
        Card topCard = theCards.getLast();
        theCards.removeLast();
        return topCard;
    }

    public void shuffleCards() {
        java.util.Collections.shuffle(theCards);
        theCards.trimToSize();
    }

    public int getSize() { return theCards.size(); }

    public String toString() {
        String s = "Size: " + theCards.size() + "\n[";
        for (int i = 0; i < theCards.size(); i++) {
            s += "\n" + theCards.get(i).toString();
        }
        s += "\n]";
        return s;
    }
}
