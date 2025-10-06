public class TicTacToeTileTester {

    public static void main(String[] args)
    {
        TicTacTile[][] board = new TicTacTile[3][3];

        for( int row = 0; row < 3; row++)
            for(int col= 0; col < 3; col++)
            {
                board[row][col] = new TicTacTile(row, col);
                board[row][col].setText(" ");
            }
    }

}
