package main.game;

import main.random.*;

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
        for (int i = cards.length-1; i > 0; i--){
            int randomIndex = RandomUtil.randint(0, i+1);

            String temp = cards[i];
            cards[i] = cards[randomIndex];
            cards[randomIndex] = temp;
        } 
    }
    public String draw(){
        String card = cards[0];
        System.arraycopy(cards, 1, cards, 0, cards.length-1);
        cards[cards.length-1] = card;
        return card;
    }
}
