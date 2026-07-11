package com.student.management;

import java.util.Scanner;

public class Main {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
        StudentManager manager = new StudentManager();
        int choice;
        do {
            System.out.println("\n====================================");
            System.out.println("    STUDENT MANAGEMENT SYSTEM");
            System.out.println("====================================");
            System.out.println("1. Add Student");
            System.out.println("2. Display Students");
            System.out.println("3. Search by ID");
            System.out.println("4. Search by Name");
            System.out.println("5. Update Student");
            System.out.println("6. Delete Student");
            System.out.println("7. Total Students");
            System.out.println("8. Class Average");
            System.out.println("9. Topper");
            System.out.println("10. Lowest Scorer");
            System.out.println("11. Pass Percentage");
            System.out.println("12. Fail Percentage");
            System.out.println("13. Display Leaderboard");
            System.out.println("14. Top 3 Students");
            System.out.println("15. Sort by ID");
            System.out.println("16. Sort by Name");
            System.out.println("17. Sort by Average");
            System.out.println("18. Sort by Total Marks");
            System.out.println("19. Sort by Department");
            System.out.println("20. Sort by Year");
            System.out.println("21. Department Report");
            System.out.println("22. Grade Report");
            System.out.println("23. Overall Report");
            System.out.println("24. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("\n----- Add Student -----");
                    System.out.print("Student ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Gender: ");
                    String gender = sc.nextLine();
                    System.out.print("Department: ");
                    String department = sc.nextLine();
                    System.out.print("Year: ");
                    int year = sc.nextInt();
                    System.out.print("Number of Subjects: ");
                    int numberOfSubjects = sc.nextInt();
                    int[] marks = new int[numberOfSubjects];
                    for (int i = 0; i < numberOfSubjects; i++) {
                        System.out.print("Marks of Subject " + (i + 1) + ": ");
                        marks[i] = sc.nextInt();
                    }
                    Student student = new Student(
                            id,
                            name,
                            age,
                            gender,
                            department,
                            year,
                            numberOfSubjects,
                            marks
                    );
                    if (manager.addStudent(student)) {
                        System.out.println("\nStudent added successfully.");
                    } else {
                        System.out.println("\nStudent ID already exists.");
                    }
                    break;

                case 2:
                    manager.displayStudents();
                    break;
                case 3:

                    System.out.print("Enter Student ID: ");
                    int searchId = sc.nextInt();
                    Student studentById = manager.searchById(searchId);
                    if (studentById != null) {
                        System.out.println(studentById);
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;

                case 4:
                    sc.nextLine();
                    System.out.print("Enter Student Name: ");
                    String searchName = sc.nextLine();
                    if (manager.searchByName(searchName).isEmpty()) {
                        System.out.println("Student not found.");
                    } else {
                        for (Student stu : manager.searchByName(searchName)) {
                            System.out.println(stu);
                        }
                    }
                    break;

                case 5:
                    System.out.print("Enter Student ID to Update: ");
                    int updateId = sc.nextInt();
                    sc.nextLine();
                    Student existingStudent = manager.searchById(updateId);
                    if (existingStudent == null) {
                        System.out.println("Student not found.");
                        break;
                    }
                    System.out.print("Enter New Name: ");
                    String newName = sc.nextLine();
                    System.out.print("Enter New Age: ");
                    int newAge = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter New Gender: ");
                    String newGender = sc.nextLine();
                    System.out.print("Enter New Department: ");
                    String newDepartment = sc.nextLine();
                    System.out.print("Enter New Year: ");
                    int newYear = sc.nextInt();
                    System.out.print("Enter Number of Subjects: ");
                    int subjectCount = sc.nextInt();
                    int[] newMarks = new int[subjectCount];
                    for (int i = 0; i < subjectCount; i++) {
                        System.out.print("Enter Marks for Subject " + (i + 1) + ": ");
                        newMarks[i] = sc.nextInt();
                    }
                    if (manager.updateStudent(updateId,
                            newName,
                            newAge,
                            newGender,
                            newDepartment,
                            newYear,
                            subjectCount,
                            newMarks)) {
                        System.out.println("Student updated successfully.");
                    } else {
                        System.out.println("Update failed.");
                    }
                    break;

                case 6:
                    System.out.print("Enter Student ID to Delete: ");
                    int deleteId = sc.nextInt();

                    if (manager.deleteStudent(deleteId)) {
                        System.out.println("Student deleted successfully.");
                    } else {
                        System.out.println("Student not found.");
                    }
                    break;
                    
                case 7:
                    System.out.println("Total Students : " + manager.getTotalStudents());
                    break;

                case 8:
                    System.out.printf("Class Average : %.2f%n",manager.getClassAverage());
                    break;

                case 9:
                    Student topper = manager.getTopper();
                    if (topper != null)
                        System.out.println(topper);
                    else
                        System.out.println("No student records.");
                    break;

                case 10:
                    Student lowest = manager.getLowestScorer();
                    if (lowest != null)
                        System.out.println(lowest);
                    else
                        System.out.println("No student records.");
                    break;

                case 11:
                    System.out.printf("Pass Percentage : %.2f%%%n",manager.getPassPercentage());
                    break;

                case 12:
                    System.out.printf("Fail Percentage : %.2f%%%n",manager.getFailPercentage());
                    break;

                case 13:
                    manager.displayLeaderboard();
                    break;

                case 14:
                    manager.displayTopThreeStudents();
                    break;

                case 15:
                    manager.sortById();
                    manager.displayStudents();
                    break;

                case 16:
                    manager.sortByName();
                    manager.displayStudents();
                    break;

                case 17:
                    manager.sortByAverage();
                    manager.displayStudents();
                    break;

                case 18:
                    manager.sortByTotalMarks();
                    manager.displayStudents();
                    break;

                case 19:
                    manager.sortByDepartment();
                    manager.displayStudents();
                    break;

                case 20:
                    manager.sortByYear();
                    manager.displayStudents();
                    break;

                case 21:
                    manager.departmentReport();
                    break;

                case 22:
                    manager.gradeReport();
                    break;

                case 23:
                    manager.overallReport();
                    break;
                    
                case 24:
                    System.out.println("\nThank you for using Student Management System.");
                    break;

                default:
                    System.out.println("\nFeature will be added in the next part.");

            }

        } while (choice != 24);

        sc.close();
	}
}
