package psmodel;

import cardutils.Card;
import cardutils.Pile;
import cardutils.Rank;
import cardutils.Suit;

import java.util.ArrayList;
import java.util.Comparator;

public class PokerHands {
    public static PokerCombo getPokerCombo(Pile hand) {
        if (hand.getSize() < 5) {
            return PokerCombo.NONE;
        }
        ArrayList<Card> handCopyList = new ArrayList<Card>(hand.getCards());
        handCopyList.sort(Comparator.comparingInt(Card::getRankValue));
        Pile sortedHand = new Pile();
        sortedHand.add(handCopyList);

        boolean flush = PokerHands.isHandFlush(hand);
        boolean straight = PokerHands.isHandStraight(sortedHand);

        int pairCount = 0;
        int tripletCount = 0;
        int quadrupletCount = 0;
        for (Rank r : Rank.values()) {
            int rankCount = hand.noOfRank(r);
            switch (rankCount) {
                case 2:
                    pairCount++;
                    break;
                case 3:
                    tripletCount++;
                    break;
                case 4:
                    quadrupletCount++;
                    break;
                default:
                    ;
            }
        }

        if (straight && flush) {
            boolean isRoyal = true;
            for (Card c : sortedHand.getCards()) {
                if (c.getRankValue() < Rank.TEN.getValue() && c.getRank() != Rank.ACE) {
                    isRoyal = false;
                    break;
                }
            }
            if (isRoyal) {
                return PokerCombo.ROYAL_FLUSH;
            }
            return PokerCombo.STRAIGHT_FLUSH;
        }
        if (quadrupletCount == 1) { return PokerCombo.FOUR_OF_A_KIND; }
        if (tripletCount == 1 && pairCount == 1) { return PokerCombo.FULL_HOUSE; }
        if (flush) { return PokerCombo.FLUSH; }
        if (straight) { return PokerCombo.STRAIGHT; }
        if (tripletCount == 1) { return PokerCombo.THREE_OF_A_KIND; }
        if (pairCount == 2) { return PokerCombo.TWO_PAIRS; }
        if (pairCount == 1) { return PokerCombo.PAIR; }
        return PokerCombo.NONE;
    }

    private static boolean isHandStraight(Pile hand) {
        boolean isStraight = true;
        for (int i = 0; i < hand.getSize() - 1; i++) {
            if (hand.get(i).getRank() == Rank.ACE) {
                if (i == 0) {
                    if (hand.get(1).getRank() != Rank.TWO && (hand.get(1).getRank() != Rank.TEN && hand.get(hand.getSize()-1).getRank() != Rank.KING)) {
                        isStraight = false;
                        break;
                    }
                }
            }
            else if (hand.get(i).getRankValue() != hand.get(i + 1).getRankValue() - 1) {
                isStraight = false;
                break;
            }
        }
        return isStraight;
    }

    private static boolean isHandFlush(Pile hand) {
        boolean isFlush = false;
        for (Suit s : Suit.values()) {
            if (hand.noOfSuit(s) == hand.getSize()) {
                isFlush = true;
                break;
            }
        }
        return isFlush;
    }
}
