public class OrderNode {
    int orderId;
    String customerName;
    String details;
    OrderNode next;

    public OrderNode(int orderId, String customerName, String details) {
        this.orderId = orderId;
        this.customerName = customerName;
        this.details = details;
        this.next = null;
    }
}