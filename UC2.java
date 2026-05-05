package TicTacToe_App;

import java.util.Random;

public class UC2 {
    static String player1 = "Player 1";
    static String player2 = "Player 2";
    static char player1Symbol;
    static char player2Symbol;
    static String currentPlayer;
    static char currentSymbol;

    public static void tossAndAssign() {
        Random rand = new Random();
        int toss = rand.nextInt(2);

        if (toss == 0) {
            currentPlayer = player1;
            currentSymbol = 'X';
            player1Symbol = 'X';
            player2Symbol = 'O';
        } else {
            currentPlayer = player2;
            currentSymbol = 'X';
            player2Symbol = 'X';
            player1Symbol = 'O';
        }

        System.out.println(currentPlayer + " starts with " + currentSymbol);
    }

    public static void main(String[] args) {
        tossAndAssign();
    }
    
}
