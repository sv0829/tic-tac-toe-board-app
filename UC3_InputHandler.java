import java.util.Scanner;

public class UC3_InputHandler {

    // Method to get valid slot input
    public static int getUserSlot() {
        Scanner sc = new Scanner(System.in);
        int slot;

        while (true) {
            System.out.print("Enter slot number (1-9): ");

            // Check if input is an integer
            if (sc.hasNextInt()) {
                slot = sc.nextInt();

                // Validate range
                if (slot >= 1 && slot <= 9) {
                    return slot; // valid input
                } else {
                    System.out.println("Invalid input! Enter number between 1 and 9.");
                }
            } else {
                System.out.println("Invalid input! Please enter a number.");
                sc.next(); // discard invalid input
            }
        }
    }

    // Main method for testing
    public static void main(String[] args) {
        int userSlot = getUserSlot();
        System.out.println("You selected slot: " + userSlot);
    }
}