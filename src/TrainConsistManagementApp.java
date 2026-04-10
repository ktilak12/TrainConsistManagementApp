import java.util.ArrayList;
import java.util.List;

public class TrainConsistUC20 {

    public static void main(String[] args) {

        // Step 1: Create bogie list (try empty and non-empty cases)
        List<String> bogieIds = new ArrayList<>();

        // Uncomment below to test non-empty case
        // bogieIds.add("A101");
        // bogieIds.add("B205");

        String searchKey = "A101";

        try {
            searchBogie(bogieIds, searchKey);
        } catch (IllegalStateException e) {
            System.out.println("Error: " + e.getMessage());
        }

        System.out.println("\nProgram continues safely...");
    }

    // Step 2: Search method with validation
    public static void searchBogie(List<String> bogieIds, String key) {

        // 🔴 Fail-Fast Validation
        if (bogieIds.isEmpty()) {
            throw new IllegalStateException("Train has no bogies. Cannot perform search.");
        }

        // Step 3: Perform search (Linear Search example)
        boolean found = false;

        for (String id : bogieIds) {
            if (id.equals(key)) {
                found = true;
                break;
            }
        }

        // Step 4: Display result
        if (found) {
            System.out.println("Bogie found ✅");
        } else {
            System.out.println("Bogie not found ❌");
        }
    }
}