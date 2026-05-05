import java.util.Random;
import java.util.Scanner;

public class uc7
{
    public static void main(String[] args)
    {
        char[][] board = new char[3][3];

        initializeBoard(board);
        printBoard(board);
        tossToDecide();

        while (true)
        {
            int userSlot = acceptUserSlot();
            int[] pos = convertSlotToIndex(userSlot);

            if (isValidMove(board, pos[0], pos[1]))
            {
                placeMove(board, pos[0], pos[1], 'X');
                break;
            }
            else
            {
                System.out.println("Invalid move! Try again.");
            }
        }

        printBoard(board);
        computerMove(board);
        printBoard(board);
    }

    public static void initializeBoard(char[][] board)
    {
        for (int i = 0; i < 3; i++)
            for (int j = 0; j < 3; j++)
                board[i][j] = '-';
    }

    public static void printBoard(char[][] board)
    {
        System.out.println("\nTic-Tac-Toe Board:");

        for (int i = 0; i < 3; i++)
        {
            for (int j = 0; j < 3; j++)
                System.out.print(board[i][j] + " ");

            System.out.println();
        }
    }

    public static void tossToDecide()
    {
        Random random = new Random();
        int toss = random.nextInt(2);

        if (toss == 0)
        {
            System.out.println("\nUser Symbol: X");
            System.out.println("Computer Symbol: O");
            System.out.println("First Turn: User");
        }
        else
        {
            System.out.println("\nUser Symbol: O");
            System.out.println("Computer Symbol: X");
            System.out.println("First Turn: Computer");
        }
    }

    public static int acceptUserSlot()
    {
        Scanner sc = new Scanner(System.in);

        while (true)
        {
            System.out.print("Enter a slot number (1-9): ");

            if (sc.hasNextInt())
            {
                int slot = sc.nextInt();

                if (slot >= 1 && slot <= 9)
                    return slot;
            }
            else
            {
                sc.next();
            }

            System.out.println("Invalid input!");
        }
    }

    public static int[] convertSlotToIndex(int slot)
    {
        return new int[]{(slot - 1) / 3, (slot - 1) % 3};
    }

    public static boolean isValidMove(char[][] board, int row, int col)
    {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-';
    }

    public static void placeMove(char[][] board, int row, int col, char symbol)
    {
        board[row][col] = symbol;
    }

    public static void computerMove(char[][] board)
    {
        Random random = new Random();

        while (true)
        {
            int slot = random.nextInt(9) + 1;
            int[] pos = convertSlotToIndex(slot);

            if (isValidMove(board, pos[0], pos[1]))
            {
                placeMove(board, pos[0], pos[1], 'O');
                System.out.println("Computer chose slot: " + slot);
                break;
            }
        }
    }
}