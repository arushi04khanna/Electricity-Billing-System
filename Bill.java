
public abstract class Bill {

    protected int previousReading;
    protected int currentReading;
    protected double totalAmount;
    protected boolean isPaid;

    // Constructor
    public Bill(int previousReading, int currentReading) {
        this.previousReading = previousReading;
        this.currentReading = currentReading;
        this.totalAmount = 0;
        this.isPaid = false;
    }

    // Abstract method
    public abstract void calculateBill();

    // Calculate consumed units
    public int getUnitsConsumed() {
        return currentReading - previousReading;
    }

    // Display bill details
    public void displayBill() {
        System.out.println("Previous Reading: " + previousReading);
        System.out.println("Current Reading: " + currentReading);
        System.out.println("Units Consumed: " + getUnitsConsumed());
        System.out.println("Total Amount: Rs. " + totalAmount);
        System.out.println("Payment Status: " + (isPaid ? "Paid" : "Unpaid"));
    }

    // Mark bill as paid
    public void markAsPaid() {
        isPaid = true;
    }
}
