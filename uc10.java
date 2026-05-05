/**
 * TicTacToe
 * UC10 detects when no moves remain (the board is full) 
 * and no winner exists, declaring a draw.
 */
public class uc10 {

    // Example board where no empty slots are left
    static char[][] board = {
        {'X', 'O', 'X'},
        {'X', 'O', 'O'},
        {'O', 'X', 'X'}
    };

    public static void main(String[] args) {
        if (isDraw()) {
            System.out.println("The game is a draw!");
        } else {
            System.out.println("The game is still ongoing.");
        }
    }

    /**
     * Traverses the board to check if any cells are still empty.
     * Returns true if the board is full (Draw), false otherwise.
     */
    static boolean isDraw() {
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                // If even one cell is '-', the game is not a draw
                if (board[i][j] == '-') {
                    return false; 
                }
            }
        }
        // If the loops finish without finding a '-', the board is full
        return true;
    }
}