package main.game;

public class Player {
    public int money;
    public int bet;
    public boolean isFolded;
    public boolean isAllIn;
    public String[] hand = new String[2];

    public Player(int money){
        this.money = money;
        this.bet = 0;
        this.isFolded = false;
        this.isAllIn = false;
    }
    // When player folds, this function is called
    public void fold(){
        this.isFolded = true;
    }
    // When player goes all in, this function is called
    public void allIn(){
        this.isAllIn = true;
        this.bet += this.money;
    }
    // When the player raises, this function is called
    public void raise(int amount){
        if (amount >= this.money){
            allIn();
        }
        else{
            this.money -= amount;
            this.bet += amount;
        }
    }
    // When the player calls, this function is called
    public void call(int amount){
        if (amount >= this.money){
            allIn();
        }
        else{
            this.money -= amount;
            this.bet += amount;
        }
    }
    // At the start of each round this function is called by the game function
    public void draw(String card1, String card2){
        this.hand[0] = card1;
        this.hand[1] = card2;
    }

    public void output(String board){
        System.out.println(board);
        System.out.println("Current Bet: " + this.bet + " | Money: " + this.money);
        System.out.println();
        System.out.println("        ["+this.hand[0] + "] [" + this.hand[1] + "]");
    }

}
