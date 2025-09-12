package psmodel;

import cardutils.Card;
import cardutils.Deck;
import cardutils.Pile;

import java.util.ArrayList;

public class PsLogic implements IPsLogic {
    public static final int GRID_SIZE = 5;
    private final Deck deck;
    private final ArrayList<Pile> piles;
    private Card nextCard;

    public PsLogic() {
        deck = new Deck();
        piles = new ArrayList<Pile>();
        for (int i = 0; i < GRID_SIZE; i++) {
            piles.add(new Pile());
        }
        nextCard = null;
    }

    public void initNewGame() {
        deck.fill();
        piles.clear();
        for (int i = 0; i < GRID_SIZE; i++) {
            piles.add(new Pile());
        }
        nextCard = null;
    }

    public int getCardCount() { return Deck.MAX_SIZE - deck.getSize(); }

    public Card pickNextCard() {
        if (nextCard != null) {
            throw new IllegalStateException("Cant draw two cards in a row without placing a card.");
        }
        nextCard = deck.dealCard();
        return nextCard;
    }

    public void addCardToPile(int pile) {
        if (nextCard == null) {
            throw new IllegalStateException("nextCard is null");
        }
        if (piles.get(pile).getSize() == GRID_SIZE) {
            throw new IllegalStateException("attempted pile is full");
        }
        piles.get(pile).add(nextCard);
        nextCard = null;
    }

    public ArrayList<Pile> getPiles() {
        ArrayList<Pile> pilesCopy = new ArrayList<Pile>();
        for (Pile pile : piles) {
            Pile pileCopy = new Pile();
            pileCopy.add(pile.getCards());
            pilesCopy.add(pileCopy);
        }
        return pilesCopy;
    }

    public boolean isGameOver() {
        return deck.getSize() <= 52 - 25; }

    private int getPilePoints(int pile) {
        int[] pointLUT = {0, 1, 3, 6, 12, 5, 10, 16, 30, 30};
        return pointLUT[PokerHands.getPokerCombo(piles.get(pile)).ordinal()];
    }

    public int getPoints() {
        int score = 0;
        for (int i = 0; i < GRID_SIZE; i++) {
            score += getPilePoints(i);
        }
        return score;
    }

    @Override
    public String toString() {
        String info = "";
        for (int i = 0; i < GRID_SIZE; i++) {
            int pilePoints = getPilePoints(i);
            info += getPilePoints(i);
            if (pilePoints >= 10) {
                info += " ";
            } else {
                info += "  ";
            }
            info += piles.get(i);
            info += "\n";
        }
        info += "Score: " + getPoints();
        return info;
    }
}
