package main;
import main.game.*;

public class Main {
    
    public static void main(String[] args) throws Exception {
        Run run = new Run();
        run.run();
    }
}

class Run{
    Deck deck = new Deck();
    PlayerInput[] playerInputs;
    public void run(){
        setUp();
        
    } 
    private void setUp(){
        // Set up the game
        Poker poker = new Poker(2, 1000, 1);
        Player[] humanPlayers = poker.getHumanPlayers();
        playerInputs = new PlayerInput[humanPlayers.length];
        for (int i = 0; i < humanPlayers.length; i++){
            playerInputs[i] = new PlayerInput(humanPlayers[i], poker);
        }
        playerInputs[0].getInput();

    }
}
