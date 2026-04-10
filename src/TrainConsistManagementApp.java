import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

// Reusing Bogie class from UC7
class Bogie {
    String name;
    int capacity;

    public Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    @Override
    public String toString() {
        return name + " (Capacity: " + capacity + ")";
    }
}

public class TrainConsistUC8 {

    public static void main(String[] args) {

        // Step 1: Create list of bogies (same as UC7)
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 78));
        bogies.add(new Bogie("First Class", 24));

        // Step 2: Convert list to stream and filter
        List<Bogie> filteredBogies = bogies.stream()
                .filter(b -> b.capacity > 60) // condition
                .collect(Collectors.toList());

        // Step 3: Display filtered bogies
        System.out.println("=== Bogies with Capacity > 60 ===");
        for (Bogie b : filteredBogies) {
            System.out.println(b);
        }

        // Program continues...
        System.out.println("\nFiltering completed successfully.");
    }
}