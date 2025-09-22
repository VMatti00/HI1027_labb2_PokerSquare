package cardutils;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Collections;

public class Pile {
    private ArrayList<Card> theCards;

    public Pile(){
        this.theCards = new ArrayList<>();
    }

    public Pile(ArrayList<Card> initialCards){
        ArrayList<Card> copy = new ArrayList<>(initialCards);
        this.theCards = copy;
    }

    public int getSize() { return theCards.size();}
    public void clear() { theCards.clear();}
    public void add(Card c) { theCards.add(c);}
    public void add(List<Card> cards) { theCards.addAll(cards);}
    public Card get(int position) { return theCards.get(position);}
    public List<Card> getCards() { return new ArrayList<>(theCards);}
    public Card remove(int position){ return theCards.remove(position);}
    public boolean remove(Card c){ return theCards.remove(c);}
    public boolean contains(Card c) { return theCards.contains(c);}
    public boolean remove(List<Card> cards) { return theCards.removeAll(cards);}
    public int noOffSuit(Suit suit){
        int s =0;
        for (Card c : theCards){
            if(c.getSuit() == suit) s++;
        }
        return s;
    }
    public int noOffRank(Rank rank){
        int r =0;
        for (Card c : theCards){
            if(c.getRank() == rank) r++;
        }
        return r;
    }


    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder("[");
        if (theCards.size() > 0) {
            builder.append(theCards.get(0).toShortString());
            for (int i = 1; i < theCards.size(); i++) {
                builder.append(", ").append(theCards.get(i).toShortString());
            }
        }
        builder.append("]");

        return builder.toString();
    }



}
