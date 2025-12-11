package com.example.ems;

import java.io.IOException;
import java.util.List;

public class EmployeeService {

    private final EmployeeRepository repo = new EmployeeRepository();

    public void addEmployee(int id, String name, String role, double salary) {
        if (repo.exists(id)) throw new IllegalArgumentException("Employee id already exists");
        repo.addEmployee(new Employee(id, name, role, salary));
    }

    public Employee getEmployee(int id) {
        return repo.getEmployee(id);
    }

    public void updateEmployee(int id, String name, String role, double salary) {
        if (!repo.exists(id)) throw new IllegalArgumentException("Employee not found");
        Employee emp = new Employee(id, name, role, salary);
        repo.updateEmployee(emp);
    }

    public void deleteEmployee(int id) {
        if (!repo.exists(id)) throw new IllegalArgumentException("Employee not found");
        repo.deleteEmployee(id);
    }

    public List<Employee> searchByName(String name) {
        return repo.searchByName(name);
    }

    public List<Employee> filterByRole(String role) {
        return repo.filterByRole(role);
    }

    public List<Employee> getAllEmployees() {
        return repo.getAll();
    }

    public void save(String file) throws IOException {
        FileStorage.saveToCSV(repo.getAll(), file);
    }

    public void load(String file) throws IOException {
        FileStorage.loadFromCSV(repo, file);
    }
}
