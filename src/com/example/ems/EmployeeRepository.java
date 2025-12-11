package com.example.ems;

import java.util.*;

public class EmployeeRepository {
    private final Map<Integer, Employee> employees = new HashMap<>();

    public void addEmployee(Employee emp) {
        employees.put(emp.getId(), emp);
    }

    public Employee getEmployee(int id) {
        return employees.get(id);
    }

    public boolean exists(int id) {
        return employees.containsKey(id);
    }

    public void updateEmployee(Employee emp) {
        employees.put(emp.getId(), emp);
    }

    public void deleteEmployee(int id) {
        employees.remove(id);
    }

    public List<Employee> getAll() {
        return new ArrayList<>(employees.values());
    }

    public List<Employee> searchByName(String name) {
        List<Employee> result = new ArrayList<>();
        for (Employee e : employees.values()) {
            if (e.getName().toLowerCase().contains(name.toLowerCase())) {
                result.add(e);
            }
        }
        return result;
    }

    public List<Employee> filterByRole(String role) {
        List<Employee> result = new ArrayList<>();
        for (Employee e : employees.values()) {
            if (e.getRole().equalsIgnoreCase(role)) {
                result.add(e);
            }
        }
        return result;
    }
}
