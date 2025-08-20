package com.progressoft.training.stackqueue;

public class StackImpl implements Stack {
    private final int size;
    private int top;
    private final boolean isDynamic;
    private Object[] elements;

    public StackImpl(int size, boolean isDynamic) {
        this.size = size;
        this.elements = new Object[size];
        this.top = -1;
        this.isDynamic = isDynamic;
    }

    @Override
    public void push(Object o) {
        if (isFull()) {
            if (isDynamic) {
                Object[] newElements = new Object[size * 2];
                System.arraycopy(elements, 0, newElements, 0, elements.length);
                elements = newElements;
            } else {
                throw new RuntimeException("Stack is full");
            }
        }
        elements[++top] = o;
    }

    @Override
    public void pop() {
        if (isEmpty()) {
            throw new StackOverflowError("Stack is empty");
        }
        top--;
    }

    @Override
    public Object peek() {
        if (isEmpty()) {
            throw new StackOverflowError("Stack is empty");
        }
        return elements[top];
    }

    @Override
    public int getCurrentSize() {

        return top + 1;
    }

    private boolean isFull() {
        return top == size - 1;
    }

    private boolean isEmpty() {
        return top == -1;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("StackImpl{elements=[");

        for (int i = 0; i <= top; i++) {
            sb.append(elements[i]);
            if (i < top) {
                sb.append(", ");
            }
        }

        sb.append("]}");
        return sb.toString();
    }

}
