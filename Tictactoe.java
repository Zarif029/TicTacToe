public class Tictactoe {

    public static void main(String[] args) {

        // Step 1: Create 3x3 board
        char[][] board = new char[3][3];

        // Step 2: Initialize with '-'
        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                board[i][j] = '-';
            }
        }

        // Step 3: Print board
        System.out.println("Tic-Tac-Toe Board:\n");

        for (int i = 0; i < 3; i++) {
            for (int j = 0; j < 3; j++) {
                System.out.print(board[i][j] + " ");
            }
            System.out.println();
        }
    }
}