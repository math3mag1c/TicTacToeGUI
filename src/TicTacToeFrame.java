import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.ArrayList;

public class TicTacToeFrame extends JFrame {
    private static final int ROWS = 3;
    private static final int COLS = 3;
    private int move = 0;
    private int moveCtr = 0;


    public int getMoveCtr() {
        return this.moveCtr;
    }

    // making a new TicTacToeButton
    public class TicTacToeButton extends JButton{
        private int row;
        private int col;

        public TicTacToeButton(int row, int col) {
            super();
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
    // bigger list of lists
    ArrayList<ArrayList<TicTacToeButton>> allButtons = new ArrayList<>();


    public TicTacToeFrame() {
        for (int r = 0; r < 3; r++) {
            allButtons.add(new ArrayList<TicTacToeButton>());
        }

        ActionListener listener = new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                TicTacToeButton clickedBtn = (TicTacToeButton) e.getSource();

                if (clickedBtn.getText().isEmpty()) {
                    moveCtr++;

                    String symbol = (move == 0) ? "X" : "O";
                    clickedBtn.setText(symbol);
                    clickedBtn.setFont(new Font("SansSerif", Font.BOLD, 200));
                    move = (move == 0) ? 1 : 0;

                    // check win/tie after move 5 because it is literally impossible to win on move 4 or less
                    if (moveCtr >= 5) {
                        if (isWin("X")) {
                            handleGameOver("Player X wins!");
                        } else if (isWin("O")) {
                            handleGameOver("Player O wins!");
                        } else if (moveCtr == 9) {
                            // the tie is being checked at move 9 because it may not be possible to tell if a tie will occur after move 7 if the player is not playing with optimal strategy
                            handleGameOver("It's a tie!");
                        }
                    }
                } else {
                    JOptionPane.showMessageDialog(TicTacToeFrame.this, "Illegal move!");
                }
            }
        };

        // initialize the matrix of buttons
        for (int r = 0; r < 3; r++) {
            for (int c = 0; c < 3; c++) {
                TicTacToeButton btn = new TicTacToeButton(r, c);
                btn.addActionListener(listener);
                allButtons.get(r).add(btn);
                this.add(btn);
            }
        }
    }

    private void handleGameOver(String message) {
        int response = JOptionPane.showConfirmDialog(this, message + "\nPlay again?", "Game Over", JOptionPane.YES_NO_OPTION);
        if (response == JOptionPane.YES_OPTION) {
            clearBoard();
        } else {
            System.exit(0);
        }
    }

    private boolean listAllEqual(String[] entries) {
        boolean allSame = true;
        String initialValue = entries[0];
        for (int i = 1; i < entries.length; i++) {
            if (!entries[i].equals(initialValue)) {
                allSame = false;
                break;
            }
        }
        return allSame;
    }

    // getting a list of all the values in a column
    private String[] getCol(int col) {
        String[] answer = new String[COLS];
        for (int row = 0; row < COLS; row++) {
            answer[row] = allButtons.get(row).get(col).getText();
        }
        return answer;
    }

    // players can win by row, column, or diagonal
    private boolean isWin(String player) {
        return (isColWin(player) || isRowWin(player)) || isDiagonalWin(player);
    }

    // using the getCol function and checking if all the values in the column are valid
    private boolean isColWin(String player) {
        boolean win = false;
        for (int i = 0; i < ROWS; i++) {
            String[] column = getCol(i);
            win = (!column[0].isEmpty() && listAllEqual(column) && column[0].equals(player));
            if (win) {
                return true;
            }
        }
        return false;
    }

    private boolean isRowWin(String player) {
        boolean win = false;
        for (int i = 0; i < ROWS; i++) {
            ArrayList<TicTacToeButton> row = allButtons.get(i);
            String[] newRow = convertToStringList(row);
            win = (!newRow[0].isEmpty() && listAllEqual(newRow) && newRow[0].equals(player));
            if (win) {
                return true;
            }
        }
        return false;
    }

    private boolean isDiagonalWin(String player) {
        String[] left_right_diag = new String[ROWS];
        for (int i = 0; i < ROWS; i++) {
            left_right_diag[i] = allButtons.get(i).get(i).getText();
        }
        if (listAllEqual(left_right_diag) && left_right_diag[0].equals(player)) {
            return true;
        }
        String[] right_left_diag = new String[ROWS];
        for (int i = 0; i < ROWS; i++) {
            right_left_diag[i] = allButtons.get(i).get(ROWS - 1 - i).getText();
        }
        return (listAllEqual(right_left_diag) &&  right_left_diag[0].equals(player));
    }

    // resetting the board
    private void clearBoard() {
        for (ArrayList<TicTacToeButton> row : allButtons) {
            for (TicTacToeButton button : row) {
                button.setText("");
            }
        }
        this.moveCtr = 0;
        this.move = 0;

    }

    public String[] convertToStringList(ArrayList<TicTacToeButton> buttonRow) {
        String[] stringList = new String[buttonRow.size()];

        for (TicTacToeButton btn : buttonRow) {
            stringList[btn.getCol()] = btn.getText();
        }

        return stringList;
    }
}