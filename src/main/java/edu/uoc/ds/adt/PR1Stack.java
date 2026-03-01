package edu.uoc.ds.adt;

import edu.uoc.ds.adt.sequential.Stack;
import edu.uoc.ds.adt.sequential.StackArrayImpl;
import edu.uoc.ds.adt.util.Point;

public class PR1Stack {

    private Stack<Point> stack;

    public PR1Stack(int length) {
        newStack(length);
    }

    public void newStack(int length) {
        stack = new StackArrayImpl<Point>(length);
    }

    public Stack<Point> getStack() {
        return this.stack;
    }

    public void push(Point c) {
        this.stack.push(c);
    }

    public Point pop() {
        return this.stack.pop();
    }
}
