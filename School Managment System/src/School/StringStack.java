//package School;
//
//public class StringStack {
//     String[] stack;
//     int top;
//     int capacity;
//
//    public StringStack(int size) {
//        capacity = size;
//        stack = new String[capacity];
//        top = -1;
//    }
//
//    public void push(String value) {
//        if (top == capacity - 1) {
//            System.out.println("Stack Overflow");
//            return;
//        }
//        stack[++top] = value;
//    }
//
//    public String pop() {
//        if (top == -1) {
//            System.out.println("Stack Underflow");
//            return null;
//        }
//        return stack[top--];
//    }
//
//    public String peek() {
//        if (top == -1) {
//            System.out.println("Stack is empty");
//            return null;
//        }
//        return stack[top];
//    }
//
//    public boolean isEmpty() {
//        return top == -1;
//    }
//
//    public int size() {
//        return top + 1;
//    }
//
//    public void display() {
//        if (isEmpty()) {
//            System.out.println("Stack is empty");
//        }  try{
//            int count = Math.min(size(), 5);
//            for (int i = 0; i < count; i++) {
//                System.out.println(stack[i]);
//            }
//        }catch (Exception e) {
//            System.out.println("Error displaying element ");
//        }
//    }
//}
//
