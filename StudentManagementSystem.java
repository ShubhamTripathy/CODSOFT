import java.io.*;
import java.util.*;

// Class to represent an individual student
class Student implements Serializable {
    private String name;
    private String rollNumber;
    private String grade;
    private int age;

    public Student(String name, String rollNumber, String grade, int age) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.grade = grade;
        this.age = age;
    }

    // Getters and setters
    public String getName() { return name; }
    public String getRollNumber() { return rollNumber; }
    public String getGrade() { return grade; }
    public int getAge() { return age; }

    public void setName(String name) { this.name = name; }
    public void setGrade(String grade) { this.grade = grade; }
    public void setAge(int age) { this.age = age; }

    @Override
    public String toString() {
        return "Roll No: " + rollNumber + ", Name: " + name + ", Age: " + age + ", Grade: " + grade;
    }
}

// Class to manage the collection of students
class StudentManagementSystem {
    private List<Student> students;
    private final String fileName = "students.dat";

    public StudentManagementSystem() {
        students = new ArrayList<>();
        loadFromFile();
    }

    // Add a student
    public void addStudent(Student student) {
        students.add(student);
        saveToFile();
        System.out.println("✅ Student added successfully!");
    }

    // Remove a student by roll number
    public void removeStudent(String rollNumber) {
        Student student = searchStudent(rollNumber);
        if (student != null) {
            students.remove(student);
            saveToFile();
            System.out.println("✅ Student removed successfully!");
        } else {
            System.out.println("⚠️ Student not found!");
        }
    }

    // Search for a student by roll number
    public Student searchStudent(String rollNumber) {
        for (Student s : students) {
            if (s.getRollNumber().equalsIgnoreCase(rollNumber)) {
                return s;
            }
        }
        return null;
    }

    // Display all students
    public void displayAllStudents() {
        if (students.isEmpty()) {
            System.out.println("⚠️ No students found!");
            return;
        }
        System.out.println("\n📋 List of Students:");
        for (Student s : students) {
            System.out.println(s);
        }
    }

    // Save students to file
    private void saveToFile() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fileName))) {
            oos.writeObject(students);
        } catch (IOException e) {
            System.out.println("⚠️ Error saving data: " + e.getMessage());
        }
    }

    // Load students from file
    @SuppressWarnings("unchecked")
    private void loadFromFile() {
        File file = new File(fileName);
        if (!file.exists()) return;

        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fileName))) {
            students = (List<Student>) ois.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("⚠️ Error loading data: " + e.getMessage());
        }
    }
}

// Main class with console-based user interface
public class StudentManagementSystemApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        StudentManagementSystem sms = new StudentManagementSystem();

        while (true) {
            System.out.println("\n===== Student Management System =====");
            System.out.println("1. Add Student");
            System.out.println("2. Remove Student");
            System.out.println("3. Search Student");
            System.out.println("4. Display All Students");
            System.out.println("5. Exit");
            System.out.print("Choose an option: ");

            String choice = sc.nextLine();

            switch (choice) {
                case "1":
                    // Add student
                    System.out.print("Enter roll number: ");
                    String rollNumber = sc.nextLine().trim();
                    if (rollNumber.isEmpty()) {
                        System.out.println("⚠️ Roll number cannot be empty!");
                        break;
                    }

                    System.out.print("Enter name: ");
                    String name = sc.nextLine().trim();
                    if (name.isEmpty()) {
                        System.out.println("⚠️ Name cannot be empty!");
                        break;
                    }

                    System.out.print("Enter age: ");
                    int age;
                    try {
                        age = Integer.parseInt(sc.nextLine().trim());
                        if (age <= 0) throw new NumberFormatException();
                    } catch (NumberFormatException e) {
                        System.out.println("⚠️ Invalid age!");
                        break;
                    }

                    System.out.print("Enter grade (e.g., A, B+): ");
                    String grade = sc.nextLine().trim();
                    if (grade.isEmpty()) {
                        System.out.println("⚠️ Grade cannot be empty!");
                        break;
                    }

                    Student student = new Student(name, rollNumber, grade, age);
                    sms.addStudent(student);
                    break;

                case "2":
                    // Remove student
                    System.out.print("Enter roll number to remove: ");
                    String rollToRemove = sc.nextLine().trim();
                    sms.removeStudent(rollToRemove);
                    break;

                case "3":
                    // Search student
                    System.out.print("Enter roll number to search: ");
                    String rollToSearch = sc.nextLine().trim();
                    Student found = sms.searchStudent(rollToSearch);
                    if (found != null) {
                        System.out.println("✅ Student found: " + found);
                    } else {
                        System.out.println("⚠️ Student not found!");
                    }
                    break;

                case "4":
                    // Display all students
                    sms.displayAllStudents();
                    break;

                case "5":
                    System.out.println("👋 Exiting Student Management System. Goodbye!");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("⚠️ Invalid choice. Please select a valid option.");
            }
        }
    }
}
