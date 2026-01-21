package logic;

public class CardCounter {

    private UnitCard card;
    private int count;

    public CardCounter(UnitCard card, int count) {
        setCard(card);
        setCount(count);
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
    private void setCard(UnitCard card){
        this.card = card;
    }

    public String toString() {
        return  this.getCard() + " x " + this.getCount();
    }

}
