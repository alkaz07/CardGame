import java.util.Objects;

public class Card {
    private Suit suit;
    private Rank rank;

    public Suit getSuit() {
        return suit;
    }

    public Rank getRank() {
        return rank;
    }

    public Card(Suit suit, Rank rank) {
        this.suit = suit;
        this.rank = rank;
    }

    @Override
    public String toString() {
        return "Card{" +
                "suit=" + suit +
                ", rank=" + rank +
                '}';
    }
//    @Override
//    public boolean equals(Object other){
////        System.out.println("this = "+this + "other = " + other);
//        if(! (other instanceof Card))
//            return false;
//        Card o = (Card)other;
////        return o.rank.equals(this.rank) && o.suit.equals(this.suit);
//        return rank == o.rank && suit == o.suit;
//    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Card card = (Card) o;
        return suit == card.suit && rank == card.rank;
    }

    @Override
    public int hashCode() {
        return Objects.hash(suit, rank);
    }
}
