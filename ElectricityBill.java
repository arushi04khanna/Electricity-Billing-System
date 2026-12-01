
public class ElectricityBill extends Bill {

    private ConnectionType connectionType;
    private int consumerId;
    private String consumerName;

    // Constructor
    public ElectricityBill(int consumerId, String consumerName,
                           int previousReading, int currentReading,
                           ConnectionType connectionType) {

        super(previousReading, currentReading);

        this.consumerId = consumerId;
        this.consumerName = consumerName;
        this.connectionType = connectionType;
    }

    // Calculate bill
    @Override
    public void calculateBill() {

        int units = getUnitsConsumed();
        double rate1, rate2, rate3;

        if (connectionType == ConnectionType.DOMESTIC) {
            rate1 = 3;
            rate2 = 5;
            rate3 = 7;
        } else {
            rate1 = 5;
            rate2 = 7;
            rate3 = 9;
        }

        if (units <= 100) {
            totalAmount = units * rate1;
        }
        else if (units <= 200) {
            totalAmount = (100 * rate1) +
                          ((units - 100) * rate2);
        }
        else {
            totalAmount = (100 * rate1) +
                          (100 * rate2) +
                          ((units - 200) * rate3);
        }
    }

    // Display connection type
    public void displayConnectionType() {
        System.out.println("Connection Type: " + connectionType);
    }

    // Getter methods
    public int getConsumerId() {
        return consumerId;
    }

    public String getConsumerName() {
        return consumerName;
    }

    public double getTotalAmount() {
        return totalAmount;
    }

    public boolean getPaymentStatus() {
        return isPaid;
    }
}
