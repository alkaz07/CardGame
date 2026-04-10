public class Main {
    public static void main(String[] args) {
        example1();
    }

    private static void example1() {
        Card card1 = new Card(Suit.Spades, Rank.Queen);
        Card card2 = new Card(Suit.Diamonds, Rank.Ten);
        System.out.println("card1 = " + card1);
        System.out.println("card2 = " + card2);

        Card card3 = new Card(Suit.Diamonds, Rank.Ten);

        if(card1.equals(card2))
            System.out.println("1 и 2 карты совпали");
        if(card2.equals(card3))
            System.out.println("2 и 3 карты совпали");
        if(card3.equals(card2))
            System.out.println("3 и 2 карты совпали");
    }
}
