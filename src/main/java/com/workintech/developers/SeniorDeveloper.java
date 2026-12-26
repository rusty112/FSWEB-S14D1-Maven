package com.workintech.developers;

public class SeniorDeveloper extends Employee {
    private static final double RAISE_RATE = 1.15;

    public SeniorDeveloper(long id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public void work() {
        System.out.println("Senior developer starts to working");
        setSalary(getSalary() * RAISE_RATE);
    }
}
