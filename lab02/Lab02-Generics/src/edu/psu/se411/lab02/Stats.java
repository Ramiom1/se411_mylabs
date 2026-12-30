package edu.psu.se411.lab02;

import java.util.List;
import java.util.NoSuchElementException;

public class Stats {

    public static <T extends Comparable<T>> T max(List<T> items) {        
        if (items.isEmpty()) {
            throw new NoSuchElementException("The list is empty");
        }
    	T largest = items.get(0);
        for (T item : items) {
            if (item.compareTo(largest) > 0) {
                largest = item;
            }
        }
        return largest;
    }
    // Part 4: this method compiles, but it is less useful than it looks.
    public static double sum(List<Number> numbers) {
        double total = 0;
        for (Number n : numbers) {
            total += n.doubleValue();
        }
        return total;
    }
}
