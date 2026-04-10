import java.util.Scanner;

public class TrainConsistUC18 {

    public static void main(String[] args) {

        // Step 1: Create array of bogie IDs (unsorted)
        String[] bogieIds = {"B101", "A205", "C309", "D410", "E512"};

        Scanner scanner = new Scanner(System.in);

        // Step 2: Take input for search key
        System.out.print("Enter Bogie ID to search: ");
        String searchKey = scanner.nextLine();

        boolean found = false;

        // Step 3: Linear Search (sequential traversal)
        for (String id : bogieIds) {

            // Step 4: Compare using equals()
            if (id.equals(searchKey)) {
                found = true;
                break; // Early termination
            }
        }

        // Step 5: Display result
        if (found) {
            System.out.println("Bogie ID found in the train ✅");
        } else {
            System.out.println("Bogie ID NOT found ❌");
        }

        // Program continues...
        System.out.println("\nSearch completed.");

        scanner.close();
    }
}