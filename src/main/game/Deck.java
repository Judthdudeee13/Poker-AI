package main.game;

public class Deck {
    private final String[] cards = new String[52];

    public Deck() {
        restock_deck();
    }

    public String[] getCards() {
        return cards.clone();
    }

    public void restock_deck(){
        String[] ranks = {"2", "3", "4", "5", "6", "7", "8", "9", "10", "J", "Q", "K", "A"};
        String[] suits = {"S", "D", "H", "C"};
        int index = 0;

        for (String suit : suits) {
            for (String rank : ranks) {
                cards[index++] = rank + suit;
            }
        }
    }

    public void shuffle(){
        
    }
}
