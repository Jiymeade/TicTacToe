
import javax.swing.JButton;

public class TicTacTile extends JButton
{
    private int row;
    private int col;

    public TicTacTile(int row, int col) {
        super(" ");
        this.row = row;
        this.col = col;
    }

    public int getRow() {
        return row;
    }

    public int getCol() {
        return col;
    }




}