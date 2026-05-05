package TicTacToe_App;

public class UC4 {
    public static int[] getRowCol(int slot) {
        int index = slot - 1;
        int row = index / 3;
        int col = index % 3;
        return new int[]{row, col};
    }

    public static void main(String[] args) {
        int[] pos = getRowCol(5);
        System.out.println(pos[0] + " " + pos[1]);
    }
    
}
