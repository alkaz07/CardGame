import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Main {
    public static void main(String[] args) {
//        example1();
        example2();
    }

    private static void example2() {
        Card[] cards = {new Card(Suit.Diamonds, Rank.Queen),
                        new Card(Suit.Hearts, Rank.King),
                        new Card(Suit.Clubs, Rank.Nine)};
        System.out.println("Arrays.toString(cards) = " + Arrays.toString(cards));

        Card toFind = new Card(Suit.Clubs, Rank.Nine);
        int k = Arrays.asList(cards).indexOf(toFind);
        System.out.println("k = " + k); //k = 2

        //Arrays.sort(cards);
        //System.out.println("cards = " + Arrays.toString(cards));

        ArrayList<Card> cardArrayList = new ArrayList<>(List.of(cards));
        System.out.println("cardArrayList = " + cardArrayList);
        cardArrayList.sort(Comparator.comparingInt(o -> o.getRank().ordinal()));
        System.out.println("cardArrayList = " + cardArrayList);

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
