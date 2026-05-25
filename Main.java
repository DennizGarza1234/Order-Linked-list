public class Main {
    public static void main(String[] args) {

        OrderLinkedList list = new OrderLinkedList();

        // Test data
        list.append(new OrderNode(1, "Alice", "Laptop"));
        list.append(new OrderNode(2, "Bob", "Phone"));
        list.append(new OrderNode(3, "Charlie", "Headphones"));
        list.append(new OrderNode(4, "David", "Keyboard"));

        System.out.println("ORIGINAL LIST:");
        list.display();

        list.reverse();

        System.out.println("\nREVERSED LIST:");
        list.display();
    }
}