public class Stack {
    private int maxSize;
    private int[] stackArray;
    private int top;

    // Constructor
    public SimpleStack(int size) {
        maxSize = size;
        stackArray = new int[maxSize];
        top = -1; // stack is initially empty
    }

    // Push method to add element to the stack
    public void push(int value) {
        if (top == maxSize - 1) {
            System.out.println("Stack is full! Cannot push " + value);
        } else {
            stackArray[++top] = value;
            System.out.println(value + " pushed to stack");
        }
    }

    // Pop method to remove and return the top element
    public int pop() {
        if (top == -1) {
            System.out.println("Stack is empty! Cannot pop.");
            return -1; // or throw exception
        } else {
            return stackArray[top--];
        }
    }

    // Peek method to look at the top element without removing it
    public int peek() {
        if (top == -1) {
            System.out.println("Stack is empty! Nothing to peek.");
            return -1; // or throw exception
        } else {
            return stackArray[top];
        }
    }

    // Check if stack is empty
    public boolean isEmpty() {
        return (top == -1);
    }

    // Check if stack is full
    public boolean isFull() {
        return (top == maxSize - 1);
    }

    // Main method to test the stack
    public static void main(String[] args) {
        SimpleStack stack = new SimpleStack(5);

        stack.push(10);
        stack.push(20);
        stack.push(30);

        System.out.println("Top element is " + stack.peek());

        System.out.println("Popped element is " + stack.pop());
        System.out.println("Popped element is " + stack.pop());

        System.out.println("Is stack empty? " + stack.isEmpty());
    }
}