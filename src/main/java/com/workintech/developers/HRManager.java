package com.workintech.developers;

public class HRManager extends Employee {
    private static final double RAISE_RATE = 1.20;
    private static final int TEAM_SIZE = 10;

    private JuniorDeveloper[] juniorDevelopers = new JuniorDeveloper[TEAM_SIZE];
    private MidDeveloper[] midDevelopers = new MidDeveloper[TEAM_SIZE];
    private SeniorDeveloper[] seniorDevelopers = new SeniorDeveloper[TEAM_SIZE];

    public HRManager(long id, String name, double salary) {
        super(id, name, salary);
    }

    @Override
    public void work() {
        System.out.println("HR manager starts to working");
        setSalary(getSalary() * RAISE_RATE);
    }

    public void addEmployee(int index, JuniorDeveloper employee) {
        addToArray(juniorDevelopers, index, employee);
    }

    public void addEmployee(int index, MidDeveloper employee) {
        addToArray(midDevelopers, index, employee);
    }

    public void addEmployee(int index, SeniorDeveloper employee) {
        addToArray(seniorDevelopers, index, employee);
    }

    private void addToArray(Employee[] employees, int index, Employee employee) {
        if (index < 0 || index >= employees.length) {
            System.out.println("Geçersiz index: " + index);
        } else if (employees[index] != null) {
            System.out.println(index + " numaralı alan dolu: " + employees[index].getName());
        } else {
            employees[index] = employee;
        }
    }
}
