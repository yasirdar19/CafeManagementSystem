public class CafeTest {
    public static void main(String[] args) {
        // Create menu items
        MenuItem cappuccino = new MenuItem("Cappuccino", 3.50, "Beverage");
        MenuItem sandwich = new MenuItem("Sandwich", 5.00, "Food");
        MenuItem muffin = new MenuItem("Muffin", 2.75, "Food");

        Cafe cafe = new Cafe();
        cafe.addMenuItem1(cappuccino);
        cafe.addMenuItem2(sandwich);
        cafe.addMenuItem3(muffin);

        // Display menu
        cafe.displayMenu();

        Order order = new Order();
        order.addItem1(cappuccino);
        order.addItem2(muffin);

        cafe.placeOrder(order);

        order.displayOrderDetails();
    }
}
