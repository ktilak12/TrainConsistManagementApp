import java.util.HashSet;
import java.util.LinkedList;

public class TrainConsistUC4 {

    public static void main(String[] args) {

        // Step 1: Ensure unique bogie IDs using HashSet
        HashSet<String> bogieSet = new HashSet<>();

        // Adding bogie IDs (duplicates will be ignored)
        bogieSet.add("Engine");
        bogieSet.add("Sleeper");
        bogieSet.add("AC");
        bogieSet.add("Cargo");
        bogieSet.add("Guard");
        bogieSet.add("AC"); // Duplicate (ignored)

        System.out.println("Unique Bogie IDs:");
        for (String bogie : bogieSet) {
            System.out.println(bogie);
        }

        // Step 2: Create LinkedList for train consist
        LinkedList<String> train = new LinkedList<>();

        // Adding bogies in order
        train.add("Engine");
        train.add("Sleeper");
        train.add("AC");
        train.add("Cargo");
        train.add("Guard");

        System.out.println("\nInitial Train Consist:");
        System.out.println(train);

        // Step 3: Insert Pantry Car at position 2 (index 1)
        train.add(1, "Pantry");

        System.out.println("\nAfter Adding Pantry Car:");
        System.out.println(train);

        // Step 4: Remove first and last bogie
        train.removeFirst();
        train.removeLast();

        // Step 5: Final output
        System.out.println("\nFinal Train Consist:");
        System.out.println(train);
    }
}