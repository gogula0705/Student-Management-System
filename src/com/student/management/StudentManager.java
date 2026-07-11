package com.student.management;

import java.util.ArrayList;

public class StudentManager {
	 // List to store students
	private ArrayList<Student> students;

    public StudentManager() {
        students = new ArrayList<>();
    }

    // Add Student
    public boolean addStudent(Student student) {
        for (Student s : students) {
            if (s.getStudentId() == student.getStudentId()) {
                return false;
            }
        }
        students.add(student);
        return true;
    }

    // Display All Students
    public void displayStudents() {
        if (students.isEmpty()) {
            System.out.println("\nNo student records found.");
            return;
        }
        System.out.println("\n========== STUDENT LIST ==========");
        for (Student student : students) {
            System.out.println(student);
        }
    }

    // Search by ID
    public Student searchById(int id) {
        for (Student student : students) {
            if (student.getStudentId() == id) {
                return student;
            }
        }
        return null;
    }

    // Search by Name
    public ArrayList<Student> searchByName(String name) {
        ArrayList<Student> result = new ArrayList<>();
        for (Student student : students) {
            if (student.getName().equalsIgnoreCase(name)) {
                result.add(student);
            }
        }
        return result;
    }

    // Update Student
    public boolean updateStudent(int id,
                                 String name,
                                 int age,
                                 String gender,
                                 String department,
                                 int year,
                                 int numberOfSubjects,
                                 int[] marks) {
        Student student = searchById(id);
        if (student == null) {
            return false;
        }
        student.setName(name);
        student.setAge(age);
        student.setGender(gender);
        student.setDepartment(department);
        student.setYear(year);
        student.setMarks(marks);
        return true;
    }

    // Delete Student
    public boolean deleteStudent(int id) {
        Student student = searchById(id);
        if (student == null) {
            return false;
        }
        students.remove(student);
        return true;
    }

    // Total Students
    public int getTotalStudents() {
        return students.size();
    }

    // Return Student List
    public ArrayList<Student> getStudents() {
        return students;
    }
    
 // Calculate Class Average
    public double getClassAverage() {
        if (students.isEmpty()) {
            return 0;
        }
        double totalAverage = 0;
        for (Student student : students) {
            totalAverage += student.getAverage();
        }
        return totalAverage / students.size();
    }

    // Find Topper
    public Student getTopper() {
        if (students.isEmpty()) {
            return null;
        }
        Student topper = students.get(0);
        for (Student student : students) {
            if (student.getAverage() > topper.getAverage()) {
                topper = student;
            }

        }
        return topper;
    }

    // Find Lowest Scorer
    public Student getLowestScorer() {
        if (students.isEmpty()) {
            return null;
        }
        Student lowest = students.get(0);
        for (Student student : students) {
            if (student.getAverage() < lowest.getAverage()) {
                lowest = student;
            }
        }
        return lowest;
    }

    // Pass Percentage
    public double getPassPercentage() {
        if (students.isEmpty()) {
            return 0;
        }
        int passCount = 0;
        for (Student student : students) {
            if (student.isPass()) {
                passCount++;
            }
        }
        return (double) passCount * 100 / students.size();
    }

    // Fail Percentage
    public double getFailPercentage() {
        if (students.isEmpty()) {
            return 0;
        }
        int failCount = 0;
        for (Student student : students) {
            if (!student.isPass()) {
                failCount++;
            }
        }
        return (double) failCount * 100 / students.size();
    }

    // Display Students Above Class Average
    public void displayStudentsAboveAverage() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        double classAverage = getClassAverage();
        System.out.println("\n===== Students Above Class Average =====");
        boolean found = false;
        for (Student student : students) {
            if (student.getAverage() > classAverage) {
                System.out.println(student);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No students found.");
        }
    }

    // Display Students Below Class Average
    public void displayStudentsBelowAverage() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        double classAverage = getClassAverage();
        System.out.println("\n===== Students Below Class Average =====");
        boolean found = false;
        for (Student student : students) {
            if (student.getAverage() < classAverage) {
                System.out.println(student);
                found = true;
            }
        }
        if (!found) {
            System.out.println("No students found.");
        }
    }

    // Display Pass Students
    public void displayPassStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n===== PASS STUDENTS =====");
        for (Student student : students) {
            if (student.isPass()) {
                System.out.println(student);
            }

        }
    }

    // Display Fail Students
    public void displayFailStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        System.out.println("\n===== FAIL STUDENTS =====");
        for (Student student : students) {
            if (!student.isPass()) {
                System.out.println(student);
            }
        }
    }
    
 // Sort by ID
    public void sortById() {
        students.sort((s1, s2) -> Integer.compare(s1.getStudentId(), s2.getStudentId()));
        System.out.println("Students sorted by ID.");
    }

    // Sort by Name
    public void sortByName() {
        students.sort((s1, s2) -> s1.getName().compareToIgnoreCase(s2.getName()));
        System.out.println("Students sorted by Name.");
    }

    // Sort by Average
    public void sortByAverage() {
        students.sort((s1, s2) -> Double.compare(s2.getAverage(), s1.getAverage()));
        System.out.println("Students sorted by Average.");
    }

    // Sort by Total Marks
    public void sortByTotalMarks() {
        students.sort((s1, s2) -> Integer.compare(s2.getTotalMarks(), s1.getTotalMarks()));
        System.out.println("Students sorted by Total Marks.");
    }

    // Sort by Department
    public void sortByDepartment() {
        students.sort((s1, s2) -> s1.getDepartment().compareToIgnoreCase(s2.getDepartment()));
        System.out.println("Students sorted by Department.");
    }

    // Sort by Year
    public void sortByYear() {
        students.sort((s1, s2) -> Integer.compare(s1.getYear(), s2.getYear()));
        System.out.println("Students sorted by Year.");
    }

    // Display Leaderboard
    public void displayLeaderboard() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        ArrayList<Student> leaderboard = new ArrayList<>(students);
        leaderboard.sort((s1, s2) -> Double.compare(s2.getAverage(), s1.getAverage()));
        System.out.println("\n==================== LEADERBOARD ====================");
        System.out.printf("%-5s %-8s %-20s %-15s %-10s %-8s%n",
                "Rank", "ID", "Name", "Department", "Average", "Grade");
        System.out.println("-----------------------------------------------------");
        int rank = 1;
        for (Student student : leaderboard) {
            System.out.printf("%-5d %-8d %-20s %-15s %-10.2f %-8s%n",
                    rank++,
                    student.getStudentId(),
                    student.getName(),
                    student.getDepartment(),
                    student.getAverage(),
                    student.getGrade());
        }
    }

    // Top 3 Students
    public void displayTopThreeStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }
        ArrayList<Student> top = new ArrayList<>(students);
        top.sort((s1, s2) -> Double.compare(s2.getAverage(), s1.getAverage()));
        System.out.println("\n========== TOP 3 STUDENTS ==========");
        int limit = Math.min(3, top.size());
        for (int i = 0; i < limit; i++) {
            System.out.println("\nRank " + (i + 1));
            System.out.println(top.get(i));
        }
    }
    
 // Search by Department
    public void searchByDepartment(String department) {
        boolean found = false;

        for (Student student : students) {
            if (student.getDepartment().equalsIgnoreCase(department)) {
                System.out.println(student);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students found in this department.");
        }
    }

    // Search by Grade
    public void searchByGrade(String grade) {
        boolean found = false;

        for (Student student : students) {
            if (student.getGrade().equalsIgnoreCase(grade)) {
                System.out.println(student);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students found with this grade.");
        }
    }

    // Search by Year
    public void searchByYear(int year) {
        boolean found = false;

        for (Student student : students) {
            if (student.getYear() == year) {
                System.out.println(student);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No students found.");
        }
    }

    // Department Report
    public void departmentReport() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        String[] departments = {
            "CSE",
            "IT",
            "ECE",
            "EEE",
            "MECH",
            "CIVIL"
        };

        System.out.println("\n========== DEPARTMENT REPORT ==========");

        for (String dept : departments) {
            int count = 0;

            for (Student student : students) {
                if (student.getDepartment().equalsIgnoreCase(dept)) {
                    count++;
                }
            }

            System.out.println(dept + " : " + count);
        }
    }

    // Grade Report
    public void gradeReport() {
        if (students.isEmpty()) {
            System.out.println("No student records found.");
            return;
        }

        String[] grades = {"O","A+","A","B","C","D","F"};

        System.out.println("\n========== GRADE REPORT ==========");

        for (String grade : grades) {
            int count = 0;

            for (Student student : students) {
                if (student.getGrade().equalsIgnoreCase(grade)) {
                    count++;
                }
            }

            System.out.println(grade + " : " + count);
        }
    }

    // Overall Report
    public void overallReport() {
        System.out.println("\n========== OVERALL REPORT ==========");
        System.out.println("Total Students : " + getTotalStudents());
        System.out.printf("Class Average : %.2f%n", getClassAverage());
        System.out.printf("Pass Percentage : %.2f%%%n", getPassPercentage());
        System.out.printf("Fail Percentage : %.2f%%%n", getFailPercentage());

        Student topper = getTopper();

        if (topper != null) {
            System.out.println("Topper : " + topper.getName());
            System.out.printf("Average : %.2f%n", topper.getAverage());
            System.out.println("Grade : " + topper.getGrade());
        }
    }

    // Display Rank of Student
    public void displayRankById(int id) {
        Student student = searchById(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        ArrayList<Student> rankList = new ArrayList<>(students);

        rankList.sort((s1, s2) ->
            Double.compare(s2.getAverage(), s1.getAverage()));

        for (int i = 0; i < rankList.size(); i++) {
            if (rankList.get(i).getStudentId() == id) {
                System.out.println(student.getName() + "'s Rank : " + (i + 1));
                return;
            }
        }
    }

    // Student Statistics
    public void studentStatistics(int id) {
        Student student = searchById(id);

        if (student == null) {
            System.out.println("Student not found.");
            return;
        }

        System.out.println("\n========== STUDENT STATISTICS ==========");
        System.out.println("Name : " + student.getName());
        System.out.println("Department : " + student.getDepartment());
        System.out.println("Year : " + student.getYear());
        System.out.println("Total Marks : " + student.getTotalMarks());
        System.out.printf("Average : %.2f%n", student.getAverage());
        System.out.println("Grade : " + student.getGrade());
        System.out.println("Result : " + (student.isPass() ? "PASS" : "FAIL"));

        displayRankById(id);
    }
}
