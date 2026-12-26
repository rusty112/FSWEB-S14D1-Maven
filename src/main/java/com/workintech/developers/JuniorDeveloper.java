package com.workintech.developers;

public class JuniorDeveloper extends Employee {
    private static final double RAISE_RATE = 1.05;

    public JuniorDeveloper(long id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public void work() {
        System.out.println("Junior developer starts to working");
        setSalary(getSalary() * RAISE_RATE);
    }
}
