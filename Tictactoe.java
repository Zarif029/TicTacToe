// UC4: Convert slot number (1–9) to row and column

import java.util.Scanner;

public class TicTacToe {

    public static void main(String[] args) {

        int slot = getUserSlot(); // from UC3

        int[] position = convertSlotToIndex(slot);

        System.out.println("Row: " + position[0]);
        System.out.println("Column: " + position[1]);
    }

    // UC3 method (can reuse)
    public static int getUserSlot() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter slot (1-9): ");
        return sc.nextInt();
    }

    // UC4 method (important)
    public static int[] convertSlotToIndex(int slot) {

        int row = (slot - 1) / 3;   // division
        int col = (slot - 1) % 3;   // modulo

        return new int[]{row, col};
    }
}