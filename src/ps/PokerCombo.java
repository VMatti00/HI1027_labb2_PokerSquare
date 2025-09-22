package ps;

public enum PokerCombo {
    NONE(0), ONEPAIR(1), TWOPAIRS(3), THREEOFAKIND(6), STRAIGHT(12),
    FLUSH(5), FULLHOUSE(10), FOUROFAKIND(16), STRAIGHTFLUSH(30), ROYALFLUSH(30);

    private final int value;
    public int getValue() {return value;}
    private PokerCombo(int value){this.value = value;}
}
