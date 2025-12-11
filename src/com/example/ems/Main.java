package com.example.ems;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String DEFAULT_CSV = "employees.csv";

    public static void main(String[] args) {
        EmployeeService service = new EmployeeService();

        // Try to load existing data (if employees.csv exists)
        try {
            service.load(DEFAULT_CSV);
            System.out.println("Loaded employees from " + DEFAULT_CSV);
        } catch (IOException e) {
            System.out.println("No existing data to load.");
        }

        Scanner sc = new Scanner(System.in);
        while (true) {
            printMenu();
            String choice = sc.nextLine().trim();
            try {
                switch (choice) {
                    case "1":
                        System.out.print("Enter id: "); int id = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter name: "); String name = sc.nextLine().trim();
                        System.out.print("Enter role: "); String role = sc.nextLine().trim();
                        System.out.print("Enter salary: "); double salary = Double.parseDouble(sc.nextLine().trim());
                        service.addEmployee(id, name, role, salary);
                        System.out.println("Employee added.");
                        break;
                    case "2":
                        System.out.print("Enter id: "); int id2 = Integer.parseInt(sc.nextLine().trim());
                        Employee e = service.getEmployee(id2);
                        System.out.println(e == null ? "Not found." : e);
                        break;
                    case "3":
                        System.out.print("Enter name to search: ");
                        List<Employee> found = service.searchByName(sc.nextLine().trim());
                        if (found.isEmpty()) System.out.println("No matches.");
                        else found.forEach(System.out::println);
                        break;
                    case "4":
                        List<Employee> all = service.getAllEmployees();
                        if (all.isEmpty()) System.out.println("No employees.");
                        else all.forEach(System.out::println);
                        break;
                    case "5":
                        System.out.print("Enter id to delete: ");
                        service.deleteEmployee(Integer.parseInt(sc.nextLine().trim()));
                        System.out.println("Deleted (if existed).");
                        break;
                    case "6":
                        System.out.print("Enter id to update: ");
                        int uid = Integer.parseInt(sc.nextLine().trim());
                        System.out.print("Enter new name: "); String n2 = sc.nextLine().trim();
                        System.out.print("Enter new role: "); String r2 = sc.nextLine().trim();
                        System.out.print("Enter new salary: "); double s2 = Double.parseDouble(sc.nextLine().trim());
                        service.updateEmployee(uid, n2, r2, s2);
                        System.out.println("Updated.");
                        break;
                    case "7":
                        service.save(DEFAULT_CSV);
                        System.out.println("Saved to " + DEFAULT_CSV);
                        break;
                    case "8":
                        service.load(DEFAULT_CSV);
                        System.out.println("Loaded from " + DEFAULT_CSV);
                        break;
                    case "9":
                        System.out.println("Exiting. Bye!");
                        sc.close();
                        return;
                    default:
                        System.out.println("Invalid option.");
                }
            } catch (IllegalArgumentException | IOException ex) {
                System.out.println("Error: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Unexpected error: " + ex.getMessage());
            }
        }
    }

    private static void printMenu() {
        System.out.println("\nEmployee Management");
        System.out.println("1. Add Employee");
        System.out.println("2. View Employee by ID");
        System.out.println("3. Search by Name");
        System.out.println("4. View All");
        System.out.println("5. Delete Employee");
        System.out.println("6. Update Employee");
        System.out.println("7. Save to CSV");
        System.out.println("8. Load from CSV");
        System.out.println("9. Exit");
        System.out.print("Choose: ");
    }
}
