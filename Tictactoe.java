// UC10: Detect draw condition

public static boolean isDraw(char[][] board) {

    // Check if any cell is empty
    for (int i = 0; i < 3; i++) {
        for (int j = 0; j < 3; j++) {
            if (board[i][j] == '-') {
                return false; // still moves left
            }
        }
    }

    return true; // no empty cells → draw
}