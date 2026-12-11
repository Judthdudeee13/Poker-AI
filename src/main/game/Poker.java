package main.game;


public class Poker {
    Deck deck = new Deck();
    Player[] players;
    Player[] humanPlayers;
    Player[] aiPlayers;
    int numberOfPlayers;
    int numberOfAIPlayers;
    int pot = 0;
    int currentBet = 0;

    public Poker(int numPlayers, int startingMoney, int numAIPlayers){
        deck.shuffle();
        players = new Player[numPlayers];
        numberOfPlayers = numPlayers;
        numberOfAIPlayers = numAIPlayers;
        for (int i = 0; i < numPlayers; i++){
            players[i] = new Player(startingMoney);
        }
        humanPlayers = new Player[numPlayers - numAIPlayers];
        aiPlayers = new Player[numAIPlayers];
        for (int i = 0; i < numPlayers; i++){
            if (i < numPlayers - numAIPlayers){
                humanPlayers[i] = players[i];
            }
            else{
                aiPlayers[i - (numPlayers - numAIPlayers)] = players[i];
            }
        }
        for (int i = 0; i < numPlayers; i++){
            players[i].draw(deck.draw(), deck.draw());
        }

    }
    public String output(){
        System.out.println("#############################");
        System.out.println("#     Texas Hold'em Poker   #");
        System.out.println("#                           #");
        System.out.println("#  Pot:"
        +this.pot+
                                "    Current Bet:"
                                +this.currentBet+   "   #");
        System.out.println("#############################");
        return " ";
    }
    public Player[] getHumanPlayers(){
        return humanPlayers;
    }
    public Player[] getAIPlayers(){
        return aiPlayers;
    }
}

