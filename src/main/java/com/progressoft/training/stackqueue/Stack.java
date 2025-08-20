package com.progressoft.training.stackqueue;

public interface Stack {
    void push(Object o);

    void pop();

    Object peek();

    int getCurrentSize();
}
