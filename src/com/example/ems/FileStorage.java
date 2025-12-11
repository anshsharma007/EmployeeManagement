package com.example.ems;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class FileStorage {

    public static void saveToCSV(List<Employee> employees, String fileName) throws IOException {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(fileName))) {
            for (Employee e : employees) {
                bw.write(e.toString());
                bw.newLine();
            }
        }
    }

    public static void loadFromCSV(EmployeeRepository repo, String fileName) throws IOException {
        File f = new File(fileName);
        if (!f.exists()) return;

        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;

                String[] arr = line.split(",", -1);
                if (arr.length < 4) continue;

                try {
                    int id = Integer.parseInt(arr[0].trim());
                    String name = arr[1].trim();
                    String role = arr[2].trim();
                    double salary = Double.parseDouble(arr[3].trim());

                    if (!repo.exists(id)) {
                        repo.addEmployee(new Employee(id, name, role, salary));
                    }
                } catch (NumberFormatException ex) {
                    // ignore invalid lines
                }
            }
        }
    }
}
