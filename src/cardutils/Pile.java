package cardutils;

import java.util.ArrayList;
public class Pile {
    private ArrayList<Card> theCards;

    public Pile() {
        this.theCards = new ArrayList<Card>();
    }

    public int getSize() { return theCards.size(); }

    public void clear() { theCards.clear(); }

    public void add(Card card) { theCards.add(card); }

    public void add(ArrayList<Card> cards) { theCards.addAll(cards); }

    public Card get(int index) {
        index = correctIndexToBounds(index);
        return theCards.get(index);
    }

    public ArrayList<Card> getCards() { return new ArrayList<Card>(theCards); }

    public Card remove(int index) {
        index = correctIndexToBounds(index);
        return theCards.remove(index);
    }

    public boolean remove(Card card) { return theCards.remove(card); }

    public boolean contains(Card card) { return theCards.contains(card); }

    public boolean remove(ArrayList<Card> cards) { return theCards.removeAll(cards); }

    public int noOfSuit(Suit suit) {
        int count = 0;
        for (Card card : theCards) {
            if (card.getSuit() == suit) count++;
        }
        return count;
    }

    public int noOfRank(Rank rank) {
        int count = 0;
        for (Card card : theCards) {
            if (card.getRank() == rank) count++;
        }
        return count;
    }

    @Override
    public String toString() {
        String s = "[";
        if (getSize() == 0) {
            return "[]";
        }
        s += theCards.getFirst().toShortString();
        for (int i = 1; i < getSize(); i++) {
            s += ", " + theCards.get(i).toShortString();
        }
        s += "]";
        return s;
    }

    private int correctIndexToBounds(int index) {
        if (index >= theCards.size()) {
            throw new IndexOutOfBoundsException();
        }
        else if (index < 0) {
            if (Math.abs(index) > theCards.size()) {
                throw new IndexOutOfBoundsException();
            }
            index += theCards.size();
        }
        return index;
    }
}
