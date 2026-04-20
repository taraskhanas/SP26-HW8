package part1_stack_inheritance;

import java.util.LinkedList;
import java.util.NoSuchElementException;

public class StackInheritance<T> extends LinkedList<T> {

    public void push(T item) {
        addFirst(item);
    }

    public T pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return removeFirst();
    }

    public T peek() {
        if (isEmpty()) {
            throw new NoSuchElementException("Stack is empty");
        }
        return getFirst();
    }

    @Override
    public boolean isEmpty() {
        return super.isEmpty();
    }

    @Override
    public int size() {
        return super.size();
    }

    @Override
    public String toString() {
        return super.toString();
    }
}