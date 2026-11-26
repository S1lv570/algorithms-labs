package ru.S1lvestr.Lab2.Lab23;

import java.util.List;

import ru.S1lvestr.Lab2.Interface.Sorting;

public class StudentSort implements Sorting<Student> {
    @Override
    public void sort(List<Student> students) {
        for (int i = 1; i < students.size(); i++) {
            Student currentValue = students.get(i);
            int j = i - 1;
            while (j >= 0 && students.get(j).compare(currentValue) > 0) {
                students.set(j + 1, students.get(j));
                j--;
            }
            students.set(j + 1, currentValue);
        }
    }
}
