package cardutils;

import java.util.ArrayList;
import java.util.Collections;

public class Deck {
    private static final ArrayList<Card> protoDeck = new ArrayList<>();
    private final ArrayList<Card> theCards;

    static {
        for (Suit s :  Suit.values()){
            for (Rank r : Rank.values()){
                protoDeck.add(new Card(r, s));
            }
        }
    }

    public Deck(){
        theCards = protoDeck;
    }

    public void fill(){
        theCards.clear();
        theCards.addAll(protoDeck);
    }

    public int getSize() {return theCards.size();}

    public Card dealCard() { return theCards.remove(theCards.size()-1); }

    public void shuffleCards() {Collections.shuffle(theCards);}

    @Override
    public String toString(){
        StringBuilder builder = new StringBuilder("[");
        if(theCards.size() > 0) {
            builder.append(theCards.get(0).toShortString());
            for (int i = 0; i < theCards.size(); i++) {
                builder.append(", ").append(theCards.get(i).toShortString());
            }
        }
        builder.append(']');
        return builder.toString();
    }

}
