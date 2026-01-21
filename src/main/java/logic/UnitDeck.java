package logic;

import java.util.ArrayList;
import java.util.Map;

public class UnitDeck {
    private ArrayList<CardCounter> cardsInDeck;
    private String deckName;

    public UnitDeck(String deckName) {
        this.setCardsInDesk(new ArrayList<>());
        this.setDeckName(deckName);
    }

    public void addCard(UnitCard newCard, int count) {
        if (count > 0) { // if > 0
            if (this.existsInDeck(newCard)) { // if exists
                for (CardCounter temp : cardsInDeck) {
                    if (temp.getCard().equals(newCard)) {
                        int old = temp.getCount();
                        temp.setCount(old + count);
                        break;
                    }
                }
            } else { // not exists
                CardCounter newCardCounter = new CardCounter(newCard, count);
                this.cardsInDeck.add(newCardCounter);
            }
        }
    }

    public void removeCard(UnitCard toRemove, int count) {
        if (count <= 0) return ;

        CardCounter target = null;

        for (CardCounter cc : cardsInDeck) {
            if (cc.getCard().equals(toRemove)) {
                target = cc;
                break;
            }
        }

        if (target == null) return;

        target.setCount(target.getCount() - count);

        if (target.getCount() == 0) {
            cardsInDeck.remove(target);
        }
    }

    public int cardCount() {
        int cnt = 0;
        for (CardCounter temp : cardsInDeck) {
            cnt += temp.getCount();
        }
        return cnt;
    }

    public String getDeckName() {
       return this.deckName;
    }

    public ArrayList<CardCounter> getCardsInDeck() {
        return this.cardsInDeck;
    }

    public void setCardsInDesk(ArrayList<CardCounter> cardsInDesk) {
        this.cardsInDeck = cardsInDesk;
    }
    public void setDeckName(String name) {
        if (name == null || name.isBlank()) {
            this.deckName = "Untitled Deck";
        } else {
            this.deckName = name;
        }
    }

    public boolean existsInDeck(UnitCard card) {
        for (CardCounter temp : this.cardsInDeck) {
            if (temp.getCard().equals(card)) return true;
        }
       return false;
    }

   public int getIndex(UnitCard card) {
       for (int i = 0; i < this.cardsInDeck.size(); i++) {
           CardCounter temp = this.cardsInDeck.get(i);
           if (temp.getCard().equals(card)) return i;
       }
       return -1; // not found
   }

   public boolean equals(UnitDeck other) {
        if (other == null) return false;
        return this.deckName.equals(other.deckName);
   }

}
