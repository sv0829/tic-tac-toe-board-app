public class UC5_ValidateMove {

    // Method to validate move
    public static boolean isValidMove(char[][] board, int row, int col) {

        // Check bounds
        if (row < 0 || row > 2 || col < 0 || col > 2) {
            System.out.println("Invalid move! Row and column must be between 0 and 2.");
            return false; 
        }

        // Check if cell is empty
        if (board[row][col] != ' ') {
            System.out.println("Invalid move! Cell already occupied.");
            return false;
        }

        // Valid move
        System.out.println("Move accepted.");
        return true;
    }

    // Test method
    public static void main(String[] args) {
        char[][] board = {
            {'X', 'O', ' '},
            {' ', 'X', ' '},
            {'O', ' ', ' '}
        };

        isValidMove(board, 0, 2); // Example test
    }
}