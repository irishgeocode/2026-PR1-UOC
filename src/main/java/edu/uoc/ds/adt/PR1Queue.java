package edu.uoc.ds.adt;

import edu.uoc.ds.adt.sequential.Queue;
import edu.uoc.ds.adt.sequential.QueueArrayImpl;
import edu.uoc.ds.adt.util.Point;

public class PR1Queue {
//    private int CAPACITY;

    private Queue<Point> queue;

    public PR1Queue(int length) {
        newQueue(length);
    }
    public void newQueue(int length) {
        queue = new QueueArrayImpl<>(length);
    }

    public Queue<Point> getQueue() {
        return this.queue;
    }

    public void add(Point c) {
        this.queue.add(c);
    }

    public Point poll() {
        return this.queue.poll();
    }
}
