public class OrderLinkedList {
    OrderNode head;

    // append
    public void append(OrderNode newNode) {
        if (head == null) {
            head = newNode;
            return;
        }

        OrderNode current = head;
        while (current.next != null) {
            current = current.next;
        }

        current.next = newNode;
    }

    // display
    public void display() {
        OrderNode current = head;

        if (current == null) {
            System.out.println("List is empty");
            return;
        }

        while (current != null) {
            System.out.println(
                current.orderId + " | " +
                current.customerName + " | " +
                current.details
            );
            current = current.next;
        }
    }

    // reverse
    public void reverse() {
        OrderNode prev = null;
        OrderNode current = head;

        while (current != null) {
            OrderNode next = current.next;
            current.next = prev;
            prev = current;
            current = next;
        }

        head = prev;
    }
}