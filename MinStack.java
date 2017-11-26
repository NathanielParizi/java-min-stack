import java.util.NoSuchElementException;

public final class MinStack {
    private static final class Node {
        final int value;
        final int minimum;
        final Node next;

        Node(int value, Node next) {
            this.value = value;
            this.next = next;
            this.minimum = next == null ? value : Math.min(value, next.minimum);
        }
    }

    private Node head;

    public void push(int value) {
        head = new Node(value, head);
    }

    public int pop() {
        Node removed = requireHead();
        head = removed.next;
        return removed.value;
    }

    public int top() {
        return requireHead().value;
    }

    public int getMin() {
        return requireHead().minimum;
    }

    private Node requireHead() {
        if (head == null) throw new NoSuchElementException("Stack is empty");
        return head;
    }

    public static void main(String[] args) {
        MinStack stack = new MinStack();
        stack.push(5);
        stack.push(2);
        stack.push(2);
        System.out.println(stack.getMin());
        stack.pop();
        System.out.println(stack.getMin());
        stack.pop();
        System.out.println(stack.getMin());
    }
}
