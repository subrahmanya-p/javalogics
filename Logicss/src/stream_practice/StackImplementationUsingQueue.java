
package stream_practice;

import java.util.LinkedList;
import java.util.Queue;

public class StackImplementationUsingQueue {

    Queue<Integer> q1 = new LinkedList<>();
    Queue<Integer> q2 = new LinkedList<>();

    void push(int value) {

        while (!q1.isEmpty()) {
            q2.add(q1.poll());
        }

        q1.add(value);

        while (!q2.isEmpty()) {
            q1.add(q2.poll());
        }
    }

    void peek() {
        if (q1.isEmpty()) {
            System.out.println("The Queue is Empty!");
            return;
        }

        System.out.println("Top Element: " + q1.peek());
    }

    void pop() {
        if (q1.isEmpty()) {
            System.out.println("The Stack is Empty!");
            return;
        }

        System.out.println("Removed: " + q1.poll());
    }

    void display() {
        System.out.println("--------------------");

        for (int value : q1) {
            System.out.println(value);
        }

        System.out.println("--------------------");
    }

    public static void main(String[] args) {

        StackImplementationUsingQueue stack =
                new StackImplementationUsingQueue();

        stack.push(12);
        stack.push(20);
        stack.push(30);
        stack.push(40);
        stack.push(50);
        stack.push(60);

        stack.peek();
        stack.display();

        stack.pop();
        stack.display();
    }
}
