import java.util.Scanner;

/**
 * TicTacToe
 * UC8 implements the continuous game loop.
 * The game alternates turns and only stops when a win or draw is detected.
 */
public class uc8 {

    static boolean gameRunning = true;
    static boolean isHumanTurn = true; // True for Human, False for Computer

    public static void main(String[] args) {
        startGameLoop();
    }

    /**
     * The main loop that continues gameplay until a win or draw.
     */
    static void startGameLoop() {
        // try-with-resources here prevents the 'sc' is never closed error
        try (Scanner sc = new Scanner(System.in)) {
            
            while (gameRunning) {
                if (isHumanTurn) {
                    System.out.println("--- Human's Turn ---");
                    // In a full game, you'd call your makeMove() method here
                    isHumanTurn = false; // Switch to Computer
                } else {
                    System.out.println("--- Computer's Turn ---");
                    // In a full game, you'd call computerMove() here
                    isHumanTurn = true; // Switch back to Human
                }

                // Temporary logic to prevent an infinite loop during testing
                // In UC9/UC10, you will replace 'false' with actual win/draw checks
                System.out.print("Is the game over? (yes/no): ");
                String status = sc.next();
                if (status.equalsIgnoreCase("yes")) {
                    gameRunning = false;
                }
            }
            System.out.println("Game Stopped.");
        }
    }
}