package logic;

public class CardCounter {

    private UnitCard card;
    private int count;

    public CardCounter(UnitCard card, int count) {
        this.setCard(card);
        this.setCount(count);
    }

    public int getCount() {
        return this.count;
    }
    public UnitCard getCard() {
        return this.card;
    }
    public void setCount(int count) {
        this.count = Math.max(count, 0);
    }
    public void setCard(UnitCard card){
        this.card = card;
    }

    public String toString() {
        return  this.getCard() + " x " + this.getCount();
    }

}
