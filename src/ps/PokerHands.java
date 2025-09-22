package ps;

import cardutils.Card;
import cardutils.Pile;
import cardutils.Rank;
import cardutils.Suit;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class PokerHands {
//    private final PokerCombo pokerCombo;
    private ArrayList<Rank> rank = new ArrayList<>(5);


    private PokerHands(){

    }



    private static boolean onePair(Pile hand){
        int[] freqArr = new int[Rank.values().length];
        for (Card c : hand.getCards()){
            freqArr[c.getRank().ordinal()]++;
        }
        for (int j : freqArr) {
            if (j == 2) return true;
        }
        return false;
    }

    private static boolean twoPairs(Pile hand){
        int[] freqArr = new int[Rank.values().length];
        for (Card c : hand.getCards()){
            freqArr[c.getRank().ordinal()]++;
        }
        int pairs = 0;
        for(int i : freqArr){
            if(i == 2) {
                pairs++ ;
            }
        }
        return pairs ==2;
    }

    private static boolean threeOfAKind(Pile hand){
        int[] freqArr = new int[Rank.values().length];
        for (Card c : hand.getCards()){
            freqArr[c.getRank().ordinal()]++;
        }
        int tOAK = 0;
        for(int i : freqArr){
            if(i == 3) {
                tOAK++ ;
            }
        }
        return tOAK == 1;
    }

    private static boolean fourOfAKind(Pile hand){
        int[] freqArr = new int[Rank.values().length];
        for (Card c : hand.getCards()){
            freqArr[c.getRank().ordinal()]++;
        }
        int fOAK = 0;
        for(int i : freqArr){
            if(i == 4) {
                fOAK++ ;
            }
        }
        return fOAK == 1;
    }

    private static boolean fullHouse(Pile hand) {
        int[] freqArr = new int[Rank.values().length];
        for (Card c : hand.getCards()) {
            freqArr[c.getRank().ordinal()]++;
        }
        boolean three = false;
        boolean two = false;

        for (int i : freqArr) {
            if (i == 3) three = true;
            if (i == 2) two = true;
        }

        return three && two;
    }

    private static boolean flush(Pile hand) {
        int[] freqSuitArr = new int[Suit.values().length];
        for (Card c : hand.getCards()) {
            freqSuitArr[c.getSuitValue()]++;
        }

        for (int i : freqSuitArr) {
            if (i == 5) return true;
        }
        return false;
    }
/*
    private static boolean straight(Pile hand){
        int[] cardsHand = new int[hand.getSize()];
        int i = 0;
        boolean stra = false;

        for (Card c : hand.getCards()){
            cardsHand[i] = c.getRankValue();
            i++;
        }

        for (int j = 0; j < hand.getSize()-1; j++) {
            if(cardsHand[i] == cardsHand[i+1]-1) stra =true;
            else stra = false;
        }
        return stra;
    }
*/

    public static PokerCombo getPokerCombo(Pile hand){
        if      (flush(hand)) return PokerCombo.FLUSH;
        else if (fullHouse(hand)) return PokerCombo.FULLHOUSE;
        else if (fourOfAKind(hand)) return PokerCombo.FOUROFAKIND;
        else if (threeOfAKind(hand)) return PokerCombo.THREEOFAKIND;
        else if (twoPairs(hand)) return PokerCombo.TWOPAIRS;
        else if (onePair(hand)) return PokerCombo.ONEPAIR;
        else return PokerCombo.NONE;
    }



}
        /*return switch (hand) {
            case onePair(hand) -> PokerCombo.ONEPAIR;
        };*/