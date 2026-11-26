package ru.S1lvestr.Lab3.Lab33;

import ru.S1lvestr.Lab2.Interface.Sorting;

import java.util.List;

public class GenericTypeInsertionSort<T extends Comparable<? super T>> implements Sorting<T> {
    @Override
    public void sort(List<T> vals) {
        if (vals.isEmpty()) return;
        for (int i = 1; i < vals.size(); i++) {
            T currentValue = vals.get(i);
            int j = i - 1;
            while (j >= 0 && vals.get(j).compareTo(currentValue) > 0) {
                vals.set(j + 1, vals.get(j));
                j--;
            }
            vals.set(j + 1, currentValue);
        }
    }
}
