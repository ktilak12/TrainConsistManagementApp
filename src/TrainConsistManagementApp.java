import java.util.Arrays;

public class TrainConsistUC17 {

    public static void main(String[] args) {

        // Step 1: Create array of bogie type names
        String[] bogieTypes = {"Sleeper", "AC Chair", "First Class", "Cargo", "Guard"};

        // Before sorting
        System.out.println("=== Before Sorting ===");
        System.out.println(Arrays.toString(bogieTypes));

        // Step 2: Sort using Arrays.sort()
        Arrays.sort(bogieTypes);

        // Step 3: Display sorted result
        System.out.println("\n=== After Sorting (Alphabetical) ===");
        System.out.println(Arrays.toString(bogieTypes));

        // Program continues...
        System.out.println("\nSorting completed successfully.");
    }
}