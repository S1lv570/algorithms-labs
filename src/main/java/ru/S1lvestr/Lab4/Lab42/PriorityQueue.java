package ru.S1lvestr.Lab4.Lab42;

public interface PriorityQueue<T extends Number> {
    void enqueue(T value);

    T dequeueMax();

    void increment(long operation, T addition);
}
