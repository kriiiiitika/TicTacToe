import java.util.Scanner;

/**
 * TicTacToe
 * UC9 detects if a player has won the game by checking
 * rows, columns, and diagonals after each move.
 */
public class uc9 {

    static char[][] board = {
        {'X', 'X', 'X'}, // Example: Row 0 is a win
        {'-', 'O', '-'},
        {'-', '-', 'O'}
    };

    public static void main(String[] args) {
        if (checkWin('X')) {
            System.out.println("Player X has won!");
        } else {
            System.out.println("No winner detected yet.");
        }
    }

    /**
     * Checks all possible winning combinations for a specific symbol.
     */
    static boolean checkWin(char symbol) {
        // 1. Check Rows and Columns using a loop
        for (int i = 0; i < 3; i++) {
            // Check Row i
            if (board[i][0] == symbol && board[i][1] == symbol && board[i][2] == symbol) {
                return true;
            }
            // Check Column i
            if (board[0][i] == symbol && board[1][i] == symbol && board[2][i] == symbol) {
                return true;
            }
        }

        // 2. Check Diagonals
        // Main Diagonal (Top-Left to Bottom-Right)
        if (board[0][0] == symbol && board[1][1] == symbol && board[2][2] == symbol) {
            return true;
        }
        // Anti-Diagonal (Top-Right to Bottom-Left)
        if (board[0][2] == symbol && board[1][1] == symbol && board[2][0] == symbol) {
            return true;
        }

        return false;
    }
}