package com.company;

import java.io.*;
import java.util.*;

public class CsvReader {

    public static Map<Integer, Employee> read(String filePath) {
        Map<Integer, Employee> employees = new HashMap<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line = br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] parts = line.split(",");

                Employee e = new Employee();
                e.id = Integer.parseInt(parts[0]);
                e.firstName = parts[1];
                e.lastName = parts[2];
                e.salary = Double.parseDouble(parts[3]);

                if (parts.length > 4 && !parts[4].isEmpty()) {
                    e.managerId = Integer.parseInt(parts[4]);
                }

                employees.put(e.id, e);
            }

        } catch (IOException e) {
            e.printStackTrace();
        }

        return employees;
    }
}
