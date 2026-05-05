import java.util.Scanner;

public class uc4 {
    public static void main(String[] args) {
        int slot = getUserSlot();
        System.out.println("Slot entered: " + slot);
    }

    static int getUserSlot() {
        // try-with-resources automatically "closes" the logic for the editor
        try (Scanner sc = new Scanner(System.in)) {
            System.out.print("Enter a slot (1-9): ");
            return sc.nextInt();
        } 
    }
}