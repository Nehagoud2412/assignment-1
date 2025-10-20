public class GroceryStoreBill {
    public static void main(String[] args) {
        double price = 49.75; // price of one item
        int quantity = 3;     // number of items purchased

        double total = price * quantity; // total before rounding
        int roundedTotal = (int) total;  // rounds down to nearest lower whole number

        System.out.println("Price of item: " + price);
        System.out.println("Quantity purchased: " + quantity);
        System.out.println("Total bill (before rounding): " + total);
        System.out.println("Total bill (rounded down): " + roundedTotal);
    }
}