package Program;

import java.util.Scanner;

import model.*;

public class Test_Program {

    public void run() {
        Scanner sc = new Scanner(System.in);
        Student_list list = new Student_list();
        boolean running = true;

         list.add_std(
            new Student("Syeda Zoobia", "CS-01", 1),
            new Student("Amna Imran",   "CS-02", 2),
            new Student("Areeba Arshad","CS-03", 1),
            new Student("Syeda Fazeen", "CS-04", 2),
            new Student("Minsa Khan",   "CS-05", 1),
            new Student("Sara Ahmed",   "CS-06", 2)
        );
        
        while (running) {
            System.out.println("\n===== MINI LMS MENU =====");
            System.out.println("1. Add Student");
            System.out.println("2. Show All Students");
            System.out.println("3. Search Student");
            System.out.println("4. Update Student Name");
            System.out.println("5. Remove Student");
            System.out.println("6. Sort by Name");
            System.out.println("7. Sort by Seat Number");
            System.out.println("0. Exit");
            System.out.print("Enter your choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume leftover newline

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Seat Number: ");
                    String seat = sc.nextLine();
                    System.out.print("Enter Semester (1 or 2): ");
                    int sem = sc.nextInt();
                    sc.nextLine();
                    list.add_std(new Student(name, seat, sem));
                    System.out.println("Student added successfully!");
                }
                case 2 -> {
                    System.out.println("----- All Students -----");
                    System.out.println(list);
                }
                case 3 -> {
                    System.out.print("Enter Seat Number to search: ");
                    String seat = sc.nextLine();
                    Student s = list.search_std(seat);
                    System.out.println((s != null) ? s : "Student not found");
                }
                case 4 -> {
                    System.out.print("Enter Seat Number to update: ");
                    String seat = sc.nextLine();
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    Student s = list.update_std(seat, newName);
                    System.out.println((s != null) ? "Name updated:\n" + s : "Student not found");
                }
                case 5 -> {
                    System.out.print("Enter Seat Number to remove: ");
                    String seat = sc.nextLine();
                    System.out.println(list.remove_std(seat));
                }
                case 6 -> {
                    list.sortByName();
                    System.out.println("Sorted by name.");
                }
                case 7 -> {
                    list.sortBySeatNum();
                    System.out.println("Sorted by seat number.");
                }
                case 0 -> {
                    running = false;
                    System.out.println("Exiting... Bye!");
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }

        sc.close();
    }
}
