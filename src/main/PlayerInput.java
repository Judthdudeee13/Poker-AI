package main;

import main.game.*;
import java.util.Scanner;

public class PlayerInput {
    private Player player;
    private Scanner input = new Scanner(System.in);
    private Poker poker;

    public PlayerInput(Player player, Poker poker){
        this.player = player;
        this.poker = poker;
    }

    public void getInput(){
        this.player.output(poker.output());
        System.out.println();
        System.out.print("Enter your action (fold, call, raise): ");
        String action = input.nextLine();
        if (action.equals("fold")){
            player.fold();      
        }
    }

}
