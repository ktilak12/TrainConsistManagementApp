// Step 1: Custom Runtime Exception
class CargoSafetyException extends RuntimeException {
    public CargoSafetyException(String message) {
        super(message);
    }
}

// Step 2: Goods Bogie class
class GoodsBogie {
    String type;   // Rectangular / Cylindrical
    String cargo;

    public GoodsBogie(String type) {
        this.type = type;
    }

    // Step 3: Method to assign cargo with validation
    public void assignCargo(String cargo) {
        try {
            // Rule: Rectangular bogie cannot carry Petroleum
            if (type.equals("Rectangular") && cargo.equals("Petroleum")) {
                throw new CargoSafetyException("Unsafe! Petroleum cannot be loaded in Rectangular bogie.");
            }

            this.cargo = cargo;
            System.out.println("Cargo assigned successfully: " + type + " → " + cargo);

        } catch (CargoSafetyException e) {
            System.out.println("Error: " + e.getMessage());

        } finally {
            System.out.println("Assignment attempt completed.\n");
        }
    }
}

// Main class
public class TrainConsistUC15 {

    public static void main(String[] args) {

        System.out.println("=== Cargo Assignment System ===\n");

        // Step 4: Create bogies
        GoodsBogie b1 = new GoodsBogie("Rectangular");
        GoodsBogie b2 = new GoodsBogie("Cylindrical");

        // Step 5: Assign cargo
        b1.assignCargo("Coal");        // Valid
        b1.assignCargo("Petroleum");   // Invalid (exception)
        b2.assignCargo("Petroleum");   // Valid

        // Program continues safely
        System.out.println("Program continues without crashing.");
    }
}