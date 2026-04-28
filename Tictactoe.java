// UC8: Continuous game loop with win/draw

import java.util.Scanner;
import java.util.Random;

public class TicTacToe {

    public static void main(String[] args) {

        char[][] board = {
                { '-', '-', '-' },
                { '-', '-', '-' },
                { '-', '-', '-' }
        };

        char playerSymbol = 'X';
        char computerSymbol = 'O';

        boolean gameOver = false;
        Scanner sc = new Scanner(System.in);

        while (!gameOver) {

            // PLAYER TURN
            printBoard(board);
            System.out.print("Enter slot (1-9): ");
            int slot = sc.nextInt();

            int[] pos = convertSlotToIndex(slot);
            int row = pos[0];
            int col = pos[1];

            if (isValidMove(board, row, col)) {
                placeMove(board, row, col, playerSymbol);
            } else {
                System.out.println("Invalid move! Try again.");
                continue;
            }

            if (checkWin(board, playerSymbol)) {
                printBoard(board);
                System.out.println("Player wins!");
                gameOver = true;
                break;
            }

            if (isBoardFull(board)) {
                printBoard(board);
                System.out.println("It's a draw!");
                break;
            }

            // COMPUTER TURN
            computerMove(board, computerSymbol);

            if (checkWin(board, computerSymbol)) {
                printBoard(board);
                System.out.println("Computer wins!");
                gameOver = true;
                break;
            }

            if (isBoardFull(board)) {
                printBoard(board);
                System.out.println("It's a draw!");
                break;
            }
        }
    }

    // UC4
    public static int[] convertSlotToIndex(int slot) {
        return new int[] { (slot - 1) / 3, (slot - 1) % 3 };
    }

    // UC5
    public static boolean isValidMove(char[][] board, int row, int col) {
        return row >= 0 && row < 3 && col >= 0 && col < 3 && board[row][col] == '-';
    }

    // UC6
    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    // UC7
    public static void computerMove(char[][] board, char symbol) {
        Random rand = new Random();

        while (true) {
            int slot = rand.nextInt(9) + 1;
            int[] pos = convertSlotToIndex(slot);

            if (isValidMove(board, pos[0], pos[1])) {
                placeMove(board, pos[0], pos[1], symbol);
                System.out.println("Computer chose slot: " + slot);
                break;
            }
        }
    }

    // WIN CHECK
    public static boolean checkWin(char[][] b, char s) {
        for (int i = 0; i < 3; i++) {
            if ((b[i][0] == s && b[i][1] == s && b[i][2] == s) ||
                    (b[0][i] == s && b[1][i] == s && b[2][i] == s)) {
                return true;
            }
        }
        return (b[0][0] == s && b[1][1] == s && b[2][2] == s) ||
                (b[0][2] == s && b[1][1] == s && b[2][0] == s);
    }

    // DRAW CHECK
    public static boolean isBoardFull(char[][] board) {
        for (char[] row : board) {
            for (char cell : row) {
                if (cell == '-')
                    return false;
            }
        }
        return true;
    }

    public static void printBoard(char[][] board) {
        System.out.println("\nBoard:");
        for (char[] row : board) {
            for (char cell : row) {
                System.out.print(cell + " ");
            }
            System.out.println();
        }
    }
}