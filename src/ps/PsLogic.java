package ps;

import cardutils.Card;
import cardutils.Deck;
import cardutils.Pile;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class PsLogic implements IPsLogic{
    private Card nextCard;
    private Deck myDeck;
    private int noOfCardsDrawn;
    private int points;
    private ArrayList<Pile> pilesArray;

    public PsLogic(){
        pilesArray = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            pilesArray.add(new Pile());
        }
        myDeck = new Deck();
        points = 0;
        noOfCardsDrawn = 0;
    }

    @Override
    public void initNewGame(){
        myDeck = new Deck();
        myDeck.shuffleCards();
        for (Pile pile : pilesArray) {
            pile.clear();
        }
//        pilesArray.clear();
        nextCard = null;
        points = 0;
        noOfCardsDrawn = 0;

    }

    @Override
    public int getCardCount() {return noOfCardsDrawn;}

    @Override
    public Card pickNextCard() throws IllegalStateException {
        if (nextCard != null) throw new IllegalStateException("There is already a card in the nextCard");
        nextCard = myDeck.dealCard();
        return nextCard;
    }

    @Override
    public void addCardToPile(int n) throws IllegalStateException {
        if(nextCard == null) throw new IllegalStateException("There is no card to add to pile");
        pilesArray.get(n).add(nextCard);
        this.noOfCardsDrawn++;
        nextCard = null;
    }

    @Override
    public List<Pile> getPiles() {
        return Collections.unmodifiableList(pilesArray);
    }

    @Override
    public boolean isGameOver(){return getCardCount()==25;}

    @Override
    public int getPoints() {
        for (Pile pile : pilesArray){
            points += PokerHands.getPokerCombo(pile).getValue();
        }
        return points;
    }

@Override
public String toString() {
    StringBuilder builder = new StringBuilder();
    for (Pile p : pilesArray){
        builder.append(p);
        builder.append("\n");
    }
//    builder.append("]");

    return builder.toString();
}


}
