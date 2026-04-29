import java.util.Scanner;

public class UC6PlaceMove {

    // Method to display board
    public static void displayBoard(char[][] board) {
        System.out.println("\nBoard:");
        
        for (int i = 0; i < board.length; i++) {
            
            for (int j = 0; j < board[i].length; j++) {
                System.out.print(board[i][j] + " ");
            }
            
            System.out.println();
        }
    }

    // Method to place move
    public static void placeMove(char[][] board, int row, int col, char symbol) {
        board[row][col] = symbol;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // Create board
        char[][] board = {
                {'-', '-', '-'},
                {'-', '-', '-'},
                {'-', '-', '-'}
        };

        // Display initial board
        displayBoard(board);

        // Get move input
        System.out.print("\nEnter row (0-2): ");
        int row = sc.nextInt();

        System.out.print("Enter column (0-2): ");
        int col = sc.nextInt();

        System.out.print("Enter symbol (X/O): ");
        char symbol = sc.next().charAt(0);

        // Check valid move
        if (board[row][col] == '-') {
            placeMove(board, row, col, symbol);
            System.out.println("\nMove placed successfully!");
        } else {
            System.out.println("\nCell already occupied!");
        }

        // Display updated board
        displayBoard(board);

        sc.close();
    }
}