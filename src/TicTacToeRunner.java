import javax.swing.*;
import java.util.Scanner;
import java.util.Scanner;
import java.awt.*;

public class TicTacToeRunner {

    // rows and columns always have length 3 in tic-tac-toe
    private static final int ROWS = 3;
    private static final int COLS = 3;

    public static void main(String[] args) {
        TicTacToeFrame TicTacToeMainFrame = new TicTacToeFrame();
        // Standard JFrame setup
        TicTacToeMainFrame.setLayout(new java.awt.GridLayout(3, 3));


        TicTacToeMainFrame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        TicTacToeMainFrame.setResizable(true);

        // setting the size of the main frame
        Toolkit tk = Toolkit.getDefaultToolkit();

        Dimension screenSize = tk.getScreenSize();
        int screenWidth = screenSize.width;
        int screenHeight = screenSize.height;

        int frameWidth = (int) (screenWidth * 0.5);
        TicTacToeMainFrame.setSize(frameWidth, frameWidth);
        TicTacToeMainFrame.setLocationRelativeTo(null);

        TicTacToeMainFrame.setVisible(true);
        }

    }
