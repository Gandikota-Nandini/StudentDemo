package com.example.StudentDemo;

import java.util.List;
import java.util.Scanner;

public class App {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StudentDAO dao = new StudentDAO();

        while (true) {

            System.out.println("\n===== Student MENU =====");
            System.out.println("1. Insert student");
            System.out.println("2. Find student By ID");
            System.out.println("3. Display All students");
            System.out.println("4. Update student");
            System.out.println("5. Delete student");
            System.out.println("6. Exit");

            int choice = sc.nextInt();

            switch (choice) {

            case 1:

                Student p = new Student();

                System.out.print("Enter ID: ");
                p.setId(sc.nextInt());

                sc.nextLine();

                System.out.print("Enter Name: ");
                p.setName(sc.nextLine());

                System.out.print("Enter Email: ");
                p.setEmail(sc.nextLine());

                System.out.print("Enter course: ");
                p.setCourse(sc.nextLine());
                

                System.out.print("Enter age ");
                p.setAge(sc.nextInt());
                dao.save(p);

                System.out.println("Student Saved");
                break;

            case 2:

                System.out.print("Enter ID: ");

                int id = sc.nextInt();

                Student student = dao.findById(id);

                if (student != null) {

                    System.out.println(student.getId());

                    System.out.println(student.getName());

                    System.out.println(student.getEmail());
                    System.out.println(student.getCourse());
                    System.out.println(student.getAge());

                } else {

                    System.out.println("Student Not Found");
                }

                break;

            case 3:

                List<Student> products = dao.findAll();

                for (Student pr : products) {

                    System.out.println(
                            pr.getId() + " "
                            + pr.getName() + " "
                            + pr.getEmail()+" "
                    +pr.getCourse()+" "
                    +pr.getAge());
                }

                break;

            case 4:

                System.out.print("Enter Student ID: ");

                int updateId = sc.nextInt();

                Student up = dao.findById(updateId);

                if (up != null) {

                    sc.nextLine();

                    System.out.print("New Name: ");
                    up.setName(sc.nextLine());
                    System.out.print("New Email: ");
                    up.setEmail(sc.next());
                    System.out.print("New course: ");
                    up.setCourse(sc.next());
                    System.out.print("New Age: ");
                    up.setAge(sc.nextInt());

                    dao.update(up);

                    System.out.println("Updated");
                }

                break;

            case 5:

                System.out.print("Enter student ID: ");

                int deleteId = sc.nextInt();

                dao.delete(deleteId);

                System.out.println("Deleted");

                break;

            case 6:

                System.out.println("Thank You");

                sc.close();

                System.exit(0);
            }
        }
    }
}
