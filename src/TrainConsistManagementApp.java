import java.util.Arrays;
import java.util.Scanner;

public class TrainConsistUC19 {

    public static void main(String[] args) {

        // Step 1: Create sorted array of bogie IDs
        String[] bogieIds = {"A101", "B205", "C309", "D410", "E512"};

        Scanner scanner = new Scanner(System.in);

        // Step 2: Take input
        System.out.print("Enter Bogie ID to search: ");
        String key = scanner.nextLine();

        int low = 0;
        int high = bogieIds.length - 1;
        boolean found = false;

        // Step 3: Binary Search
        while (low <= high) {

            int mid = (low + high) / 2;

            // Step 4: Compare using compareTo()
            int result = bogieIds[mid].compareTo(key);

            if (result == 0) {
                System.out.println("Bogie ID found at index: " + mid + " ✅");
                found = true;
                break;
            } else if (result < 0) {
                low = mid + 1; // Search right half
            } else {
                high = mid - 1; // Search left half
            }
        }

        // Step 5: Result if not found
        if (!found) {
            System.out.println("Bogie ID NOT found ❌");
        }

        System.out.println("\nSearch completed.");

        scanner.close();
    }
}