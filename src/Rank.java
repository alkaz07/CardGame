public enum Rank {
    Two, Three, Four, Five, Six, Seven, Eight, Nine, Ten,
    Jack, Queen, King, Ace;

    @Override
    public String toString() {
        switch (this){
            case Two:   case Three: case Four: case Five:   case Six:
            case Seven: case Eight: case Nine: case Ten:
                return Integer.toString(2+ordinal());
            default:
                return name().substring(0,1);
        }
    }
}
