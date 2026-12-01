
import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    static Scanner sc = new Scanner(System.in);

    // Store consumers and bills
    static ArrayList<Consumer> consumers = new ArrayList<>();
    static ArrayList<ElectricityBill> bills = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n================================");
            System.out.println("    ELECTRICITY BILLING SYSTEM");
            System.out.println("================================");

            System.out.println("1. Register Consumer");
            System.out.println("2. Calculate Electricity Bill");
            System.out.println("3. View All Consumers");
            System.out.println("4. View Billing History");
            System.out.println("5. Mark Bill as Paid");
            System.out.println("6. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    registerConsumer();
                    break;

                case 2:
                    calculateBill();
                    break;

                case 3:
                    viewConsumers();
                    break;

                case 4:
                    viewHistory();
                    break;

                case 5:
                    markPaid();
                    break;

                case 6:
                    System.out.println("Thank you for using our system!");
                    break;

                default:
                    System.out.println("Invalid choice!");
            }

        } while (choice != 6);
    }

    // 1. Register Consumer
    public static void registerConsumer() {

        System.out.println("\n--- Consumer Registration ---");

        System.out.print("Enter Consumer ID: ");
        int id = sc.nextInt();

        if (id <= 0) {
            System.out.println("ID must be positive!");
            return;
        }

        // Check duplicate ID
        for (Consumer c : consumers) {
            if (c.getConsumerId() == id) {
                System.out.println("Consumer ID already exists!");
                return;
            }
        }

        sc.nextLine();

        System.out.print("Enter Consumer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Address: ");
        String address = sc.nextLine();

        if (name.trim().isEmpty() || address.trim().isEmpty()) {
            System.out.println("Name and address cannot be empty!");
            return;
        }

        System.out.println("Select Connection Type:");
        System.out.println("1. Domestic");
        System.out.println("2. Commercial");

        int type = sc.nextInt();

        ConnectionType connectionType;

        if (type == 1) {
            connectionType = ConnectionType.DOMESTIC;
        }
        else if (type == 2) {
            connectionType = ConnectionType.COMMERCIAL;
        }
        else {
            System.out.println("Invalid connection type!");
            return;
        }

        Consumer c = new Consumer(id, name, address, connectionType);

        consumers.add(c);

        System.out.println("Consumer registered successfully!");
    }

    // 2. Calculate Electricity Bill
    public static void calculateBill() {

        System.out.println("\n--- Calculate Electricity Bill ---");

        System.out.print("Enter Consumer ID: ");
        int id = sc.nextInt();

        Consumer selectedConsumer = null;

        // Find consumer
        for (Consumer c : consumers) {
            if (c.getConsumerId() == id) {
                selectedConsumer = c;
                break;
            }
        }

        if (selectedConsumer == null) {
            System.out.println("Consumer not found!");
            return;
        }

        System.out.print("Enter Previous Meter Reading: ");
        int previous = sc.nextInt();

        System.out.print("Enter Current Meter Reading: ");
        int current = sc.nextInt();

        // Validate readings
        if (previous < 0 || current < 0) {
            System.out.println("Readings cannot be negative!");
            return;
        }

        if (current < previous) {
            System.out.println("Current reading cannot be less than previous reading!");
            return;
        }

        // Create bill
        ElectricityBill bill = new ElectricityBill(
            id,
            selectedConsumer.getName(),
            previous,
            current,
            selectedConsumer.getConnectionType()
        );

        bill.calculateBill();

        bills.add(bill);

        System.out.println("\n--- Electricity Bill ---");
        System.out.println("Consumer Name: " + selectedConsumer.getName());
        bill.displayConnectionType();
        bill.displayBill();
    }

    // 3. View All Consumers
    public static void viewConsumers() {

        System.out.println("\n--- Registered Consumers ---");

        if (consumers.isEmpty()) {
            System.out.println("No consumers registered yet!");
            return;
        }

        for (Consumer c : consumers) {
            System.out.println("------------------------");
            c.displayDetails();
        }
    }

    // 4. View Billing History
    public static void viewHistory() {

        System.out.println("\n--- Billing History ---");

        if (bills.isEmpty()) {
            System.out.println("No billing history available!");
            return;
        }

        for (ElectricityBill bill : bills) {

            System.out.println("------------------------");

            System.out.println("Consumer ID: " + bill.getConsumerId());
            System.out.println("Consumer Name: " + bill.getConsumerName());

            bill.displayBill();
        }
    }

    // 5. Mark Bill as Paid
    public static void markPaid() {

        System.out.println("\n--- Mark Bill as Paid ---");

        System.out.print("Enter Consumer ID: ");
        int id = sc.nextInt();

        // Find latest unpaid bill for this consumer
        for (int i = bills.size() - 1; i >= 0; i--) {

            ElectricityBill bill = bills.get(i);

            if (bill.getConsumerId() == id &&
                !bill.getPaymentStatus()) {

                bill.markAsPaid();

                System.out.println("Payment marked successfully!");
                return;
            }
        }

        System.out.println("No unpaid bill found for this consumer!");
    }

public static int readInt() {

    while (!sc.hasNextInt()) {
        System.out.println("Invalid input! Please enter a number.");
        sc.next();
    }

    return sc.nextInt();
}

}
