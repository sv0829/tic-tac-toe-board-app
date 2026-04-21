public class UC4_SlotConversion {

    // Method to convert slot to row and column
    public static int[] convertSlotToIndex(int slot) {
        int index = slot - 1; // convert to zero-based index

        int row = index / 3;
        int col = index % 3;

        return new int[]{row, col};
    }

    // Test method
    public static void main(String[] args) {
        int slot = 5;

        int[] position = convertSlotToIndex(slot);

        System.out.println("Slot " + slot +
                " mapped to Row: " + position[0] +
                ", Column: " + position[1]);
    }
}