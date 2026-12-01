package task5;

import java.util.ArrayDeque;
import java.util.Queue;

public class SimpleBlockingQueue<T> {

    private final Queue<T> queue = new ArrayDeque<>();
    private final int capacity;

    public SimpleBlockingQueue(int capacity) {
        if (capacity <= 0) {
            throw new IllegalArgumentException("Вместимость должна быть больше нуля");
        }

        this.capacity = capacity;
    }

    public synchronized void enqueue(T item) throws InterruptedException {
        while (queue.size() >= capacity) {
            wait();
        }

        queue.add(item);
        notifyAll();
    }

    public synchronized T dequeue() throws InterruptedException {
        while (queue.isEmpty()) {
            wait();
        }

        T element = queue.remove();
        notifyAll();

        return element;
    }

    public synchronized int size() {
        return queue.size();
    }
}
