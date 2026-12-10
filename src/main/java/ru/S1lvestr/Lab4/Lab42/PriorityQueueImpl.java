package ru.S1lvestr.Lab4.Lab42;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class PriorityQueueImpl implements PriorityQueue<Integer> {
    private static class Node {
        public int value;
        public long operationId;

        Node(int value, long operationId) {
            this.value = value;
            this.operationId = operationId;
        }
    }

    private long operationsCounter = 1;
    private final Map<Long, Integer> positions = new HashMap<>();
    private final List<Node> heap = new ArrayList<>();

    private long getOperationId() {
        return this.operationsCounter++;
    }

    private void swap(int index, int secondIndex) {
        Node item = this.heap.get(index);
        Node secondItem = this.heap.get(secondIndex);
        this.heap.set(index, secondItem);
        this.heap.set(secondIndex, item);
        this.positions.put(item.operationId, secondIndex);
        this.positions.put(secondItem.operationId, index);

    }

    private void siftUp(int index) {
        while (index > 0) {
            int parent = (index - 1) / 2;
            if (!(this.heap.get(index).value > this.heap.get(parent).value)) break;
            this.swap(index, parent);
            index = parent;
        }
    }

    private void siftDown(int index) {
        while (2 * index + 1 < this.heap.size()) {
            int leftBranch = 2 * index + 1;
            int rightBranch = 2 * index + 2;
            int largest = leftBranch;
            if (
                rightBranch < this.heap.size()
                && this.heap.get(rightBranch).value > this.heap.get(leftBranch).value
            ) largest = rightBranch;
            if (this.heap.get(index).value >= this.heap.get(largest).value) break;
            this.swap(index, largest);
            index = largest;
        }
    }

    @Override
    public void enqueue(Integer value) {
        long operationId = this.getOperationId();
        this.heap.add(new Node(value, operationId));
        int index = this.heap.size() - 1;
        this.positions.put(operationId, index);
        this.siftUp(index);
    }

    @Override
    public Integer dequeueMax() {
        if (this.heap.isEmpty()) return null;
        Node result = this.heap.getFirst();
        this.positions.remove(result.operationId);
        if (this.heap.size() == 1) { // Не делаем ничего лишнего, если куча содержит только 1 элемент
            this.heap.removeFirst();
            return result.value;
        }
        Long operationId = this.heap.getLast().operationId;
        this.heap.set(0, this.heap.getLast());
        this.positions.put(operationId, 0);
        this.heap.removeLast();
        this.siftDown(0);
        return result.value;
    }

    @Override
    public void increment(long operation, Integer addition) {
        Integer index = this.positions.get(operation);
        if (index == null) return;
        this.heap.get(index).value += addition;
        this.siftUp(index);
    }
}
