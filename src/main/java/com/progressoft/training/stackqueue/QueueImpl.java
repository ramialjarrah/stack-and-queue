package com.progressoft.training.stackqueue;


public class QueueImpl implements Queue {

    private int size;
    private int currentSize;
    private int head;
    private int tail;
    private Object[] elements;
    private final boolean isDynamic;

    public QueueImpl(int size, boolean isDynamic) {
        this.size = size;
        this.currentSize = 0;
        this.elements = new Object[size];
        this.isDynamic = isDynamic;
        head = -1;
        tail = -1;
    }

    @Override
    public void enqueue(Object o) {
        if (isFull()) {
            if (isDynamic) {
                size = size * 2;
                Object[] newElements = new Object[size * 2];
                System.arraycopy(elements, 0, newElements, 0, elements.length);
                elements = newElements;
            } else {
                throw new RuntimeException("Queue is full");
            }
        }

        if (isEmpty()) head = 0;
        tail = (tail + 1) % size;
        elements[tail] = o;
        currentSize++;
    }

    @Override
    public void dequeue() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }
        if (head == tail) {
            head = -1;
            tail = -1;
        } else {
            head = (head + 1) % size;
        }
        currentSize--;
        ++head;
    }

    @Override
    public Object peek() {
        if (isEmpty()) {
            throw new RuntimeException("Queue is empty");
        }

        return elements[head];
    }

    @Override
    public int getCurrentSize() {
        return currentSize;
    }

    private boolean isEmpty() {
        return currentSize == 0;
    }

    private boolean isFull() {
        return currentSize == size;
    }

    @Override
    public int getSize() {
        return size;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("QueueImpl{elements=[");

        for (int i = 0; i < currentSize; i++) {
            sb.append(elements[i]);
            if (i < currentSize - 1) {
                sb.append(", ");
            }
        }

        sb.append("]}");
        return sb.toString();
    }

}
