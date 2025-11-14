//author nisma
// 1. Single Responsibility Principle (SRP)
class Product {
    private String name;
    private double price;

    public Product(String name, double price) {
        this.name = name;
        this.price = price;
    }

    public String getName() { return name; }
    public double getPrice() { return price; }
}

class InvoicePrinter {
    public void printInvoice(Product product) {
        System.out.println("Invoice for: " + product.getName());
        System.out.println("Total Price: Rs. " + product.getPrice());
    }
}


// 2. Open/Closed Principle (OCP)


abstract class Payment {
    public abstract void makePayment(double amount);
}

class CashPayment extends Payment {
    public void makePayment(double amount) {
        System.out.println("Paid Rs. " + amount + " using Cash.");
    }
}

class CardPayment extends Payment {
    public void makePayment(double amount) {
        System.out.println("Paid Rs. " + amount + " using Card.");
    }
}


// 3. Liskov Substitution Principle (LSP)


class Delivery {
    public void deliver(String item) {
        System.out.println("Delivering " + item + " by normal delivery.");
    }
}

class ExpressDelivery extends Delivery {
    @Override
    public void deliver(String item) {
        System.out.println("Delivering " + item + " by express delivery!");
    }
}


// 4. Interface Segregation Principle (ISP)


interface Orderable {
    void placeOrder();
}

interface Cancellable {
    void cancelOrder();
}

class OnlineOrder implements Orderable, Cancellable {
    public void placeOrder() {
        System.out.println("Order placed successfully!");
    }

    public void cancelOrder() {
        System.out.println("Order cancelled successfully!");
    }
}


// 5. Dependency Inversion Principle (DIP)
interface Notifier {
    void send(String message);
}

class EmailNotifier implements Notifier {
    public void send(String message) {
        System.out.println("Email sent: " + message);
    }
}

class SMSNotifier implements Notifier {
    public void send(String message) {
        System.out.println("SMS sent: " + message);
    }
}

class OrderManager {
    private Notifier notifier;

    public OrderManager(Notifier notifier) {
        this.notifier = notifier;
    }

    public void completeOrder(String item) {
        notifier.send("Your order for " + item + " is complete!");
    }
}


// MAIN CLASS


public class solid_code {
    public static void main(String[] args) {

        System.out.println(" SOLID Principles Example  ");

        // SRP
        Product p = new Product("Headphones", 7500);
        InvoicePrinter invoice = new InvoicePrinter();
        invoice.printInvoice(p);

        // OCP
        Payment payment = new CardPayment();
        payment.makePayment(p.getPrice());

        // LSP
        Delivery delivery = new ExpressDelivery();
        delivery.deliver(p.getName());

        // ISP
        OnlineOrder order = new OnlineOrder();
        order.placeOrder();

        // DIP
        Notifier notifier = new SMSNotifier();
        OrderManager manager = new OrderManager(notifier);
        manager.completeOrder(p.getName());

        System.out.println(" End of Example ");
    }
}