import cardutils.*;
import psmodel.PokerHands;
import psmodel.PsLogic;

public class Testing {
    public static void main(String[] args) {
        Deck deck1 = new Deck();
        Deck deck2 = new Deck();

        Pile pile1 = new Pile();
        Pile pile2 = new Pile();

        pile1.add(deck1.dealCard());
        pile1.add(deck1.dealCard());
        pile1.add(deck1.dealCard());
        pile2.add(deck2.dealCard());
        pile2.add(deck2.dealCard());
        pile2.add(deck2.dealCard());
        System.out.println(pile1);
        System.out.println(pile2);

        System.out.println(pile1.remove(2));
        System.out.println(pile1.remove(1));
        System.out.println(pile1.remove(0));

        System.out.println(pile2.remove(-3));
        System.out.println(pile2.remove(-2));
        System.out.println(pile2.remove(-1));

        System.out.println(pile1);
        System.out.println(pile2);

        System.out.println("-----------------");

        PsLogic psl = new PsLogic();
        System.out.println(psl);
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 5; j++) {
                psl.pickNextCard();
                psl.addCardToPile(i);
            }
        }
        System.out.println(psl);

        Pile royalFlush = new Pile();
        royalFlush.add(new Card(Rank.ACE, Suit.CLUBS));
        royalFlush.add(new Card(Rank.TEN, Suit.CLUBS));
        royalFlush.add(new Card(Rank.JACK, Suit.CLUBS));
        royalFlush.add(new Card(Rank.QUEEN, Suit.CLUBS));
        royalFlush.add(new Card(Rank.KING, Suit.CLUBS));
        System.out.println(royalFlush);
        System.out.println(PokerHands.getPokerCombo(royalFlush));
        Pile flush = new Pile();
        flush.add(new Card(Rank.ACE, Suit.CLUBS));
        flush.add(new Card(Rank.TEN, Suit.CLUBS));
        flush.add(new Card(Rank.JACK, Suit.CLUBS));
        flush.add(new Card(Rank.QUEEN, Suit.CLUBS));
        flush.add(new Card(Rank.NINE, Suit.CLUBS));
        System.out.println(flush);
        System.out.println(PokerHands.getPokerCombo(flush));
        Pile flush2 = new Pile();
        flush2.add(new Card(Rank.ACE, Suit.CLUBS));
        flush2.add(new Card(Rank.TEN, Suit.CLUBS));
        flush2.add(new Card(Rank.NINE, Suit.CLUBS));
        flush2.add(new Card(Rank.QUEEN, Suit.CLUBS));
        flush2.add(new Card(Rank.KING, Suit.CLUBS));
        System.out.println(flush2);
        System.out.println(PokerHands.getPokerCombo(flush2));
        Pile straight = new Pile();
        straight.add(new Card(Rank.ACE, Suit.SPADES));
        straight.add(new Card(Rank.TEN, Suit.CLUBS));
        straight.add(new Card(Rank.JACK, Suit.CLUBS));
        straight.add(new Card(Rank.QUEEN, Suit.CLUBS));
        straight.add(new Card(Rank.KING, Suit.CLUBS));
        System.out.println(straight);
        System.out.println(PokerHands.getPokerCombo(straight));
    }
}
