import java.util.ArrayList;
import java.util.List;

public class TrainConsistUC1 {

    public static void main(String[] args) {

        // Welcome Message
        System.out.println("=== Train Consist Management App ===");

        // Initialize empty train consist using ArrayList
        List<String> trainConsist = new ArrayList<>();

        // Display initial state
        System.out.println("\nTrain consist initialized.");

        // Display initial bogie count
        System.out.println("Initial bogie count: " + trainConsist.size());

        // Program continues...
        System.out.println("\nSystem is ready to add bogies...");
    }
}