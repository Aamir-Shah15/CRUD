package com.kodnest.jdbc.delete;

import java.sql.*;
import java.util.Scanner;

public class EmployeeCRUD {

    static String dpath = "com.mysql.cj.jdbc.Driver";
    static String url = "jdbc:mysql://localhost:3306/Gt?user=root&password=2000";

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n===== EMPLOYEE CRUD MENU =====");
            System.out.println("1. Create Employee");
            System.out.println("2. Read Employee by ID");
            System.out.println("3. Update Employee Name");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    createEmployee(sc);
                    break;

                case 2:
                    readEmployee(sc);
                    break;

                case 3:
                    updateEmployee(sc);
                    break;

                case 4:
                    deleteEmployee(sc);
                    break;

                case 5:
                    System.out.println("Thank you! Program ended.");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid choice! Try again.");
            }
        }
    }

    // CREATE
    static void createEmployee(Scanner sc) {
        String sql = "INSERT INTO Employee (id, name, gender, salary) VALUES (?, ?, ?, ?)";

        try (Connection con = DriverManager.getConnection(url);
             PreparedStatement ps = con.prepareStatement(sql)) {

            Class.forName(dpath);

            System.out.print("Enter id: ");
            int id = sc.nextInt();

            System.out.print("Enter name: ");
            String name = sc.next();

            System.out.print("Enter gender: ");
            String gender = sc.next();

            System.out.print("Enter salary: ");
            int salary = sc.nextInt();

            ps.setInt(1, id);
            ps.setString(2, name);
            ps.setString(3, gender);
            ps.setInt(4, salary);

            int nora = ps.executeUpdate();
            System.out.println(nora > 0 ? "Employee inserted" : "Insert failed");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // READ
    static void readEmployee(Scanner sc) {
        String sql = "SELECT * FROM Employee WHERE id = ?";

        try (Connection con = DriverManager.getConnection(url);
             PreparedStatement ps = con.prepareStatement(sql)) {

            Class.forName(dpath);

            System.out.print("Enter employee id: ");
            int id = sc.nextInt();

            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {
                System.out.println("ID     : " + rs.getInt("id"));
                System.out.println("Name   : " + rs.getString("name"));
                System.out.println("Gender : " + rs.getString("gender"));
                System.out.println("Salary : " + rs.getInt("salary"));
            } else {
                System.out.println("Employee not found");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  UPDATE
    static void updateEmployee(Scanner sc) {
        String sql = "UPDATE Employee SET name = ? WHERE id = ?";

        try (Connection con = DriverManager.getConnection(url);
             PreparedStatement ps = con.prepareStatement(sql)) {

            Class.forName(dpath);

            System.out.print("Enter employee id: ");
            int id = sc.nextInt();

            System.out.print("Enter new name: ");
            String name = sc.next();

            ps.setString(1, name);
            ps.setInt(2, id);

            int nora = ps.executeUpdate();
            System.out.println(nora > 0 ? "Employee updated" : "Employee not found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    //  DELETE
    static void deleteEmployee(Scanner sc) {
        String sql = "DELETE FROM Employee WHERE id = ?";

        try (Connection con = DriverManager.getConnection(url);
             PreparedStatement ps = con.prepareStatement(sql)) {

            Class.forName(dpath);

            System.out.print("Enter employee id: ");
            int id = sc.nextInt();

            ps.setInt(1, id);
            int nora = ps.executeUpdate();

            System.out.println(nora > 0 ? "Employee deleted" : "Employee not found");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

