import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class TicTacToeFrame extends JFrame {
    private JPanel mainPanel;
    private JPanel iconPanel;
    private JPanel displayPanel;
    private JPanel statsPanel;
    private JPanel buttonPanel;

    private JLabel iconLabel;
    private ImageIcon gameIcon;

    private JTextArea gameLog;
    private JScrollPane scroller;

    private JButton quitButton;
    private TicTacTile[][] boardButtons = new TicTacTile[3][3];

    private JTextField playerXWinsField;
    private JTextField playerOWinsField;
    private JTextField tieField;

    private int xWins = 0;
    private int oWins = 0;
    private int ties = 0;
    private int moveCount = 0;
    private String currentPlayer = "X";

    public TicTacToeFrame() {
        super("Tic Tac Toe GUI");

        mainPanel = new JPanel(new BorderLayout());
        add(mainPanel);

        createIconPanel();
        createDisplayPanel();
        createStatsPanel();
        createButtonPanel();

        setSize(500, 600);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setVisible(true);
    }

    private void createIconPanel() {
        iconPanel = new JPanel();
        iconLabel = new JLabel("Tic Tac Toe", JLabel.CENTER);
        iconLabel.setVerticalTextPosition(JLabel.BOTTOM);
        iconLabel.setHorizontalTextPosition(JLabel.CENTER);
        iconPanel.add(iconLabel);
        mainPanel.add(iconPanel, BorderLayout.NORTH);
    }

    private void createDisplayPanel() {
        displayPanel = new JPanel(new GridLayout(3, 3));
        ButtonListener listener = new ButtonListener();

        for (int row = 0; row < 3; row++) {
            for (int col = 0; col < 3; col++) {
                boardButtons[row][col] = new TicTacTile(row, col);
                boardButtons[row][col].setFont(new Font("Arial", Font.BOLD, 50));
                boardButtons[row][col].setText("");
                boardButtons[row][col].addActionListener(listener);
                displayPanel.add(boardButtons[row][col]);
            }
        }

        mainPanel.add(displayPanel, BorderLayout.CENTER);
    }

    private void createStatsPanel() {
        statsPanel = new JPanel(new GridLayout(3, 2));
        statsPanel.setBorder(BorderFactory.createTitledBorder("Game Stats"));

        playerXWinsField = new JTextField("0", 5);
        playerOWinsField = new JTextField("0", 5);
        tieField = new JTextField("0", 5);

        for (JTextField field : new JTextField[]{playerXWinsField, playerOWinsField, tieField}) {
            field.setEditable(false);
        }

        statsPanel.add(new JLabel("Player X Wins:"));
        statsPanel.add(playerXWinsField);
        statsPanel.add(new JLabel("Player O Wins:"));
        statsPanel.add(playerOWinsField);
        statsPanel.add(new JLabel("Ties:"));
        statsPanel.add(tieField);

        mainPanel.add(statsPanel, BorderLayout.SOUTH);
    }

    private void createButtonPanel() {
        buttonPanel = new JPanel(new FlowLayout());

        quitButton = new JButton("Quit");
        quitButton.addActionListener(e -> System.exit(0));

        buttonPanel.add(quitButton);
        mainPanel.add(buttonPanel, BorderLayout.PAGE_END);
    }

    private class ButtonListener implements ActionListener {
        public void actionPerformed(ActionEvent e) {
            TicTacTile tile = (TicTacTile) e.getSource();
            if (!tile.getText().equals("")) {
                JOptionPane.showMessageDialog(null, "Illegal move! Try another square.");
                return;
            }

            tile.setText(currentPlayer);
            moveCount++;

            if (moveCount >= 5 && isWin(currentPlayer)) {
                if (currentPlayer.equals("X")) xWins++; else oWins++;
                updateStats();
                showEndDialog("Player " + currentPlayer + " wins!");
                return;
            }

            if (moveCount == 9 && !isWin("X") && !isWin("O")) {
                ties++;
                updateStats();
                showEndDialog("It's a tie!");
                return;
            }

            currentPlayer = currentPlayer.equals("X") ? "O" : "X";
        }
    }

    private boolean isWin(String player) {

        for (int r = 0; r < 3; r++) {
            if (boardButtons[r][0].getText().equals(player) &&
                    boardButtons[r][1].getText().equals(player) &&
                    boardButtons[r][2].getText().equals(player)) return true;
        }

        for (int c = 0; c < 3; c++) {
            if (boardButtons[0][c].getText().equals(player) &&
                    boardButtons[1][c].getText().equals(player) &&
                    boardButtons[2][c].getText().equals(player)) return true;
        }

        if (boardButtons[0][0].getText().equals(player) &&
                boardButtons[1][1].getText().equals(player) &&
                boardButtons[2][2].getText().equals(player)) return true;

        if (boardButtons[0][2].getText().equals(player) &&
                boardButtons[1][1].getText().equals(player) &&
                boardButtons[2][0].getText().equals(player)) return true;

        return false;
    }

    private void showEndDialog(String message) {
        int response = JOptionPane.showConfirmDialog(this,
                message + "\nPlay again?", "Game Over",
                JOptionPane.YES_NO_OPTION);

        if (response == JOptionPane.YES_OPTION) {
            resetBoard();
        } else {
            System.exit(0);
        }
    }

    private void resetBoard() {
        for (TicTacTile[] row : boardButtons) {
            for (TicTacTile tile : row) {
                tile.setText("");
                tile.setEnabled(true);
            }
        }
        currentPlayer = "X";
        moveCount = 0;
    }

    private void updateStats() {
        playerXWinsField.setText(String.valueOf(xWins));
        playerOWinsField.setText(String.valueOf(oWins));
        tieField.setText(String.valueOf(ties));
    }
}
