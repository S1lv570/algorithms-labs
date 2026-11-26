package ru.S1lvestr.Lab4.Lab41;


public class MinStackImpl implements MinStack<Integer> {
    private static class Node {
        Integer data;
        Node previous;
        int currentMin;
        // Используется только при инициализации первого элемента
        Node(Integer data) {
            this.data = data;
            this.currentMin = data;
        }
        // Используется только для не пустого стека
        Node(Integer data, Node previous) {
            this.data = data;
            this.previous = previous;
            this.currentMin = Math.min(data, previous.currentMin);
        }
    }

    private Node head;

    @Override
    public void push(Integer value) {
        Node newItem;
        if (this.head == null) {
            newItem = new Node(value);
        } else newItem = new Node(value, this.head);
        this.head = newItem;
    }

    @Override
    public Integer pop() {
        if (this.head == null) return null;
        Node removedItem = this.head;
        this.head = this.head.previous;
        return removedItem.data;
    }

    @Override
    public Integer top() {
        if (this.head == null) return null;
        return this.head.data;
    }

    @Override
    public Integer min() {
        if (this.head == null) return null;
        return this.head.currentMin;
    }
}