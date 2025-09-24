package tasktwo;
import java.util.ArrayList;
import java.util.Scanner;

//Student class (Model)
class Student {
 int id;
 String name;
 double marks;

 // Constructor
 Student(int id, String name, double marks) {
     this.id = id;
     this.name = name;
     this.marks = marks;
 }

 // Display student details
 public void display() {
     System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
 }
}

//Main class (System with CRUD)
public class StudentRecordSystem {
 private static ArrayList<Student> studentList = new ArrayList<>();
 private static Scanner sc = new Scanner(System.in);

 // Add student
 public static void addStudent() {
     System.out.print("Enter Student ID: ");
     int id = sc.nextInt();
     sc.nextLine(); // clear buffer
     System.out.print("Enter Student Name: ");
     String name = sc.nextLine();
     System.out.print("Enter Marks: ");
     double marks = sc.nextDouble();

     studentList.add(new Student(id, name, marks));
     System.out.println("✅ Student added successfully!");
 }

 // View all students
 public static void viewStudents() {
     if (studentList.isEmpty()) {
         System.out.println("⚠️ No students found.");
         return;
     }
     System.out.println("\n--- Student Records ---");
     for (Student s : studentList) {
         s.display();
     }
 }

 // Update student details
 public static void updateStudent() {
     System.out.print("Enter Student ID to update: ");
     int id = sc.nextInt();
     sc.nextLine();

     for (Student s : studentList) {
         if (s.id == id) {
             System.out.print("Enter new Name: ");
             s.name = sc.nextLine();
             System.out.print("Enter new Marks: ");
             s.marks = sc.nextDouble();
             System.out.println("✅ Student updated successfully!");
             return;
         }
     }
     System.out.println("⚠️ Student ID not found.");
 }

 // Delete student
 public static void deleteStudent() {
     System.out.print("Enter Student ID to delete: ");
     int id = sc.nextInt();

     for (Student s : studentList) {
         if (s.id == id) {
             studentList.remove(s);
             System.out.println("✅ Student deleted successfully!");
             return;
         }
     }
     System.out.println("⚠️ Student ID not found.");
 }

 // Main program
 public static void main(String[] args) {
     boolean running = true;
     System.out.println("===== Student Record Management System =====");

     while (running) {
         System.out.println("\nMenu:");
         System.out.println("1. Add Student");
         System.out.println("2. View Students");
         System.out.println("3. Update Student");
         System.out.println("4. Delete Student");
         System.out.println("5. Exit");
         System.out.print("Enter your choice: ");
         int choice = sc.nextInt();

         switch (choice) {
             case 1: addStudent(); break;
             case 2: viewStudents(); break;
             case 3: updateStudent(); break;
             case 4: deleteStudent(); break;
             case 5:
                 running = false;
                 System.out.println("Exiting... Goodbye!");
                 break;
             default: System.out.println("Invalid choice, try again!");
         }
     }
     sc.close();
 }
}
