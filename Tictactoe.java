// UC5: Validate user move

public class TicTacToe {

    public static void main(String[] args) {

        char[][] board = {
                {'-', '-', '-'},
                {'-', '-', '-'},
                {'-', '-', '-'}
        };

        int row = 1;
        int col = 1;

        boolean isValid = isValidMove(board, row, col);

        if (isValid) {
            System.out.println("Move is valid");
        } else {
            System.out.println("Invalid move");
        }
    }

    // UC5 method
    public static boolean isValidMove(char[][] board, int row, int col) {
 
        // Boundary check 
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            return false ;  
        }

        // Cell empty check
        if (board[row][col] != '-') {
            return false;
        }

        return true;
    }
}