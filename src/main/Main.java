package main;
import main.game.Deck;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.println("Hello, World!");
        Deck deck = new Deck();
        String[] cards = deck.getCards();
        for (String card: cards){
            System.out.println(card);
        }
        deck.shuffle();
    }
}

class Run{
    public void run(){
        
    }    
}
