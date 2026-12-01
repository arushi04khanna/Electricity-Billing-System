
public class Consumer {

    private int consumerId;
    private String name;
    private String address;
    private ConnectionType connectionType;

    // Constructor
    public Consumer(int consumerId, String name, String address, ConnectionType connectionType) {
        this.consumerId = consumerId;
        this.name = name;
        this.address = address;
        this.connectionType = connectionType;
    }

    // Display consumer details
    public void displayDetails() {
        System.out.println("Consumer ID: " + consumerId);
        System.out.println("Name: " + name);
        System.out.println("Address: " + address);
        System.out.println("Connection Type: " + connectionType);
    }

    // Getter methods
    public int getConsumerId() {
        return consumerId;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public ConnectionType getConnectionType() {
        return connectionType;
    }
}
