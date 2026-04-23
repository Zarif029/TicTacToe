// UC3: Accept User Slot Input (1–9)

import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        int slot = getUserSlot();  // method call

        System.out.println("Selected Slot: " + slot);
    }

    // Method to read user input
    public static int getUserSlot() {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a slot number (1-9): ");
        int slot = scanner.nextInt();

        return slot; // return to main
    }
}