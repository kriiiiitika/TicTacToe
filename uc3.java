import java.util.Scanner;

public class uc3 {
    public static void main(String[] args) {
        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);
    }

    static int getUserSlot() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a slot (1-9): ");
        int slot = sc.nextInt();
        // Closing the scanner here can sometimes cause issues with System.in,
        // but it removes the "Resource leak" warning in the editor.
        sc.close();
        return slot;
    }
}