package com.progressoft.training.stackqueue;

public interface Queue {
    void enqueue(Object o);
    void dequeue();
    Object peek();
    int getCurrentSize();
    int getSize();
}
