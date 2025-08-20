package com.progressoft.training.stackqueue;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Stack stack = new StackImpl(3, true);
        stack.push(5);
        stack.push("9");
        stack.push(7);
        stack.push(8);
        System.out.println(stack);
        System.out.println(stack.peek());
        stack.pop();
        System.out.println(stack);
        System.out.println(stack.peek());

        Queue queue = new QueueImpl(3, true);
        queue.enqueue(1);
        queue.enqueue(2);
        queue.enqueue(3);
        queue.enqueue(5);
        queue.enqueue(7);
        queue.enqueue(6);
        queue.enqueue(8);
        System.out.println(queue);
        System.out.println(queue.getCurrentSize());
        System.out.println(queue.getSize());

        queue.dequeue();
        queue.dequeue();
        System.out.println(queue);
        System.out.println(queue.getCurrentSize());
        System.out.println(queue.getSize());
        System.out.println(queue.peek());
    }
}