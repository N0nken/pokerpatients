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
    }
}
