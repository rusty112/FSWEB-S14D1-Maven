package com.workintech.developers;

public class MidDeveloper extends Employee {
    private static final double RAISE_RATE = 1.10;

    public MidDeveloper(long id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public void work() {
        System.out.println("Mid developer starts to working");
        setSalary(getSalary() * RAISE_RATE);
    }
}
