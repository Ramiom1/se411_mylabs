package edu.psu.se411.lab02;

/** Holds one item of type T. */
public class Box<T> {

    private final T item;

    public Box(T item) {
        this.item = item;
    }

    public T get() {
        return item;
    }
}