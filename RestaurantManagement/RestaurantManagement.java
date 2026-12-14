import java.util.Scanner;

class Order {
    private int orderId;
    private String Name;
    private String foodName;
    private double price;

    // Constructor
    public Order(int orderId, String Name,
                 String foodName, double price) {
        this.orderId = orderId;
        this.Name = Name;
        this.foodName = foodName;
        this.price = price;
    }

    // Getters
    public int getOrderId() {
        return orderId;
    }

    public String getUsername() {
        return Name;
    }

    public String getFoodName() {
        return foodName;
    }

    public double getPrice() {
        return price;
    }
}


// 2. CIRCULAR QUEUE CLASS

class CircularQueue {

    private Order[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    // Constructor
    public CircularQueue(int capacity) {
        this.capacity = capacity;
        queue = new Order[capacity];

        front = 0;
        rear = -1;
        size = 0;
    }

    // Method 1: Add a new order
    public void addOrder(Order order) {

        if (size == capacity) {
            System.out.println("Queue is full!");
            return;
        }

        // Circular movement using modulo
        rear = (rear + 1) % capacity;

        queue[rear] = order;
        size++;

        System.out.println("Order added successfully!");
    }

    // Method 2: Display all orders
    public void displayAllOrders() {

        if (size == 0) {
            System.out.println("No orders available.");
            return;
        }

        System.out.println("\n=== ALL ORDERS ===");

        System.out.printf("%-12s %-15s %-15s %-10s%n", "Order ID", "Username", "Food", "Price");

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            displayOrdersInRow(queue[index]);
        }
    }

    // Method 3: Display the first order
    public void displayFirstOrder() {

        if (size == 0) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.println("\nFIRST ORDER:");
        displayOrdersInRow(queue[front]);
    }

    // Method 4: Display the last order
    public void displayLastOrder() {

        if (size == 0) {
            System.out.println("Queue is empty.");
            return;
        }

        System.out.println("\nLAST ORDER:");
        displayOrdersInRow(queue[rear]);
    }

    // Method 5: Count all orders
    public void countOrders() {

        System.out.println("\nTotal pending orders: " + size);
    }

    // Method 6: Search order using ID
    public void searchOrderById(int id) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            int index = (front + i) % capacity;

            if (queue[index].getOrderId() == id) {

                System.out.println("\nORDER FOUND:");
                displayOrdersInRow(queue[index]);

                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Order ID not found.");
        }
    }

    // Method 7: Display one order horizontally
    public void displayOrdersInRow(Order order) {

        System.out.print(order.getOrderId() + "\t");
        System.out.print(order.getUsername() + "\t");
        System.out.print(order.getFoodName() + "\t");
        System.out.println("$" + order.getPrice());
    }

    // Additional method: Process the first order
    //  FIFO removal operation.
    public void processFirstOrder() {

        if (size == 0) {
            System.out.println("No orders to process.");
            return;
        }

        System.out.println("\nProcessing order:");
        displayOrdersInRow(queue[front]);

        queue[front] = null;

        front = (front + 1) % capacity;
        size--;

        // Reset positions when queue becomes empty
        if (size == 0) {
            front = 0;
            rear = -1;
        }
    }
}


// 3. MAIN CLASS

public class RestaurantManagement {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create a circular queue with capacity 10
        CircularQueue restaurant = new CircularQueue(10);

        System.out.println(" ");
        System.out.println(" RESTAURANT ORDER MANAGEMENT");
        System.out.println("  ");

        // Ask how many orders to receive
        int numberOfOrders;

        while (true) {

            System.out.print("How many orders do you want? ");

            try {
                numberOfOrders = input.nextInt();

                if (numberOfOrders > 10) {
                    System.out.println("You cannot order more than 10 orders!");
                    System.out.println(" ");
                }
                else if (numberOfOrders < 1) {
                    System.out.println("Please enter at least 1 order!");
                }
                else {
                    break;
                }

            } catch (java.util.InputMismatchException e) {

                System.out.println("Invalid input! Please enter a number.");
                input.nextLine();
            }

        }

        // Receive customer orders
        for (int i = 0; i < numberOfOrders; i++) {

            System.out.println("\nEnter Order " + (i + 1));

            System.out.print("Order ID: ");
            int id = input.nextInt();
            input.nextLine();

            System.out.print("Username: ");
            String username = input.nextLine();

            System.out.print("Food Name: ");
            String food = input.nextLine();

            System.out.print("Price: ");
            double price = input.nextDouble();

            // Create an Order object
            Order order = new Order(id, username, food, price);

            // Insert the order into the queue
            restaurant.addOrder(order);
        }

        // Display all orders
        restaurant.displayAllOrders();

        // Display first order
        restaurant.displayFirstOrder();

        // Display last order
        restaurant.displayLastOrder();

        // Count orders
        restaurant.countOrders();

        // Search for an order
        System.out.print("\nEnter Order ID to search: ");
        int searchId = input.nextInt();

        restaurant.searchOrderById(searchId);

        input.close();
    }
}