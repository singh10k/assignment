package com.company;

import java.util.Map;

public class Analyzer {

    private Map<Integer, Employee> employees;

    public Analyzer(Map<Integer, Employee> employees) {
        this.employees = employees;
        buildHierarchy();
    }

    private void buildHierarchy() {
        for (Employee e : employees.values()) {
            if (e.managerId != null) {
                Employee manager = employees.get(e.managerId);
                manager.subordinates.add(e);
            }
        }
    }

    public void checkSalaries() {
        System.out.println("=== Salary Analysis ===");

        for (Employee manager : employees.values()) {
            if (manager.subordinates.isEmpty()) continue;

            double avg = manager.subordinates.stream()
                    .mapToDouble(e -> e.salary)
                    .average()
                    .orElse(0);

            double min = avg * 1.2;
            double max = avg * 1.5;

            if (manager.salary < min) {
                System.out.println(manager.getFullName() +
                        " earns less than required by " + (min - manager.salary));
            } else if (manager.salary > max) {
                System.out.println(manager.getFullName() +
                        " earns more than expected by " + (manager.salary - max));
            }
        }
    }

    public void checkReportingLines() {
        System.out.println("=== Reporting Line Analysis ===");

        for (Employee e : employees.values()) {
            int depth = getDepth(e);

            if (depth > 4) {
                System.out.println(e.getFullName() +
                        " exceeds by " + (depth - 4));
            }
        }
    }

    private int getDepth(Employee e) {
        int depth = 0;

        while (e.managerId != null) {
            e = employees.get(e.managerId);
            depth++;
        }

        return depth;
    }

}
