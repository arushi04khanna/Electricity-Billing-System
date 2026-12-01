# Electricity Billing Management System

## About the Project
The Electricity Billing Management System is a Java-based console application designed to manage consumer accounts, calculate electricity bills using slab-based rates, and track payment status.

## Features
- Register consumers with unique IDs.
- Support Domestic and Commercial connections.
- Calculate electricity bills based on meter readings.
- Apply different billing rates according to units consumed.
- View registered consumers and billing history.
- Mark bills as paid.
- Validate user input to prevent invalid entries.

## Technologies Used
- Java
- Object-Oriented Programming (OOP)
- ArrayList
- Enum
- Scanner Class

## OOP Concepts Used
- **Abstraction:** The `Bill` class defines the common billing structure.
- **Inheritance:** `ElectricityBill` extends the abstract `Bill` class.
- **Method Overriding:** The `calculateBill()` method is implemented in `ElectricityBill`.
- **Encapsulation:** Consumer and billing data are managed using classes and methods.
- **Enum:** `ConnectionType` represents Domestic and Commercial connections.

## Project Structure
```text
ElectricityBillingSystem/
│
├── Main.java
├── Consumer.java
├── ConnectionType.java
├── Bill.java
└── ElectricityBill.java
```

## How to Run

1. Open the project folder in VS Code.
2. Open the terminal.
3. Compile the Java files:

```bash
javac *.java
```

4. Run the application:

```bash
java Main
```

## Billing Slabs

| Units Consumed | Domestic Rate | Commercial Rate |
|---|---:|---:|
| First 100 units | ₹3/unit | ₹5/unit |
| Next 100 units | ₹5/unit | ₹7/unit |
| Above 200 units | ₹7/unit | ₹9/unit |

*The billing calculation uses progressive slabs.*

## Storage
The application uses Java `ArrayList` collections to store consumer details and billing records during program execution.

## Future Improvements
- Permanent storage using files or a database.
- User-configurable electricity rates.
- More detailed billing reports.

## Author
Developed as a Java Object-Oriented Programming project.
