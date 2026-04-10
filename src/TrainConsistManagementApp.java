public class TrainConsistUC16 {

    public static void main(String[] args) {

        // Step 1: Create array of capacities
        int[] capacities = {72, 78, 24, 60, 90};

        System.out.println("=== Before Sorting ===");
        printArray(capacities);

        // Step 2: Bubble Sort logic
        int n = capacities.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {

                // Step 3: Compare adjacent elements
                if (capacities[j] > capacities[j + 1]) {

                    // Step 4: Swap
                    int temp = capacities[j];
                    capacities[j] = capacities[j + 1];
                    capacities[j + 1] = temp;
                }
            }
        }

        // Step 5: Display sorted array
        System.out.println("\n=== After Sorting (Ascending) ===");
        printArray(capacities);

        // Program continues...
        System.out.println("\nSorting completed successfully.");
    }

    // Utility method to print array
    public static void printArray(int[] arr) {
        for (int value : arr) {
            System.out.print(value + " ");
        }
        System.out.println();
    }
}