import java.util.Locale;
import java.util.Scanner;

public class Invoice {
    String partNumber;
    String partDescription;
    int quantity;
    double pricePerItem;

    Invoice(String partNumber, String partDescription, int quantity, double pricePerItem) {
        this.partNumber = partNumber;
        this.partDescription = partDescription;
        this.quantity = quantity;
        this.pricePerItem = pricePerItem;
    }

    double getInvoiceAmount() {
        return quantity * pricePerItem;
    }

    void print() {
        System.out.println("Part #: " + partNumber);
        System.out.println("Description: " + partDescription);
        System.out.println("Quantity: " + quantity);
        System.out.println("Price per item: $" + pricePerItem);
        System.out.println("Invoice Amount: $" + getInvoiceAmount());
        System.out.println("----------------------------");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        sc.useLocale(Locale.US); // fixes the comma vs period problem

        System.out.print("How many invoices? ");
        int n = sc.nextInt();
        sc.nextLine();

        Invoice[] invoices = new Invoice[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\nInvoice " + (i + 1) + ":");
            System.out.print("Part number: ");
            String partNumber = sc.nextLine();
            System.out.print("Part description: ");
            String partDescription = sc.nextLine();
            System.out.print("Quantity: ");
            int quantity = sc.nextInt();
            System.out.print("Price per item: ");
            double price = sc.nextDouble();
            sc.nextLine();

            invoices[i] = new Invoice(partNumber, partDescription, quantity, price);
        }

        System.out.println("\n===== All Invoices =====");
        for (Invoice inv : invoices) {
            inv.print();
        }
    }
}