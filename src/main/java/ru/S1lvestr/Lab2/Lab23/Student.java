package ru.S1lvestr.Lab2.Lab23;

import java.util.Comparator;

public class Student {
    private final String name;
    private final int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public int compare(Student value) {
        return Comparator.comparing(Student::getName)
                .thenComparing(Student::getAge)
                .compare(this, value);
    }
}
