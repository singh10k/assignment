package com.company;

import java.util.Map;

public class Main {

    public static void main(String[] args) {

        String filePath = "D:\\employees.csv";

        Map<Integer, Employee> employees = CsvReader.read(filePath);

        Analyzer analyzer = new Analyzer(employees);

        analyzer.checkSalaries();
        analyzer.checkReportingLines();
    }
}
