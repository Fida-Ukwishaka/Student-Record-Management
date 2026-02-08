import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {

        ArrayList<Student> students = new ArrayList<>();
        Scanner input = new Scanner(System.in);
        String fileName = "Students.txt";

        
        try {
            File file = new File(fileName);

            if (!file.exists()) {
                System.out.println("File not found.");
                return;
            }

            Scanner fileReader = new Scanner(file);

            if (!fileReader.hasNext()) {
                System.out.println("File is empty.");
                return;
            }

            while (fileReader.hasNext()) {

                int id = fileReader.nextInt();
                String name = fileReader.next();
                int age = fileReader.nextInt();
                double score = fileReader.nextDouble();

                students.add(new Student(id, name, age, score));
            }

            fileReader.close();
            System.out.println("Loaded " + students.size() + " students from file.");

        } catch (Exception e) {
            System.out.println("Error reading file.");
            return;
        }

        
        System.out.println("\n--- Student List ---");
        for (Student s : students) {
            System.out.println(s);
        }

        
        double total = 0;
        Student top = students.get(0);
        Student lowest = students.get(0);

        for (Student s : students) {

            total += s.getScore();

            if (s.getScore() > top.getScore()) {
                top = s;
            }

            if (s.getScore() < lowest.getScore()) {
                lowest = s;
            }
        }

        System.out.println("\nAverage score: " + (total / students.size()));
        System.out.println("Top student: " + top.getName() + " (" + top.getScore() + ")");
        System.out.println("Lowest student: " + lowest.getName() + " (" + lowest.getScore() + ")");

        
        System.out.println("\n1. Add student");
        System.out.println("2. Update score");
        System.out.print("Choose: ");
        int choice = input.nextInt();

        if (choice == 1) {

            System.out.print("Enter ID: ");
            int newId = input.nextInt();

            
            boolean exists = false;
            for (Student s : students) {
                if (s.getId() == newId) {
                    exists = true;
                    break;
                }
            }

            if (exists) {
                System.out.println("ID already exists. Cannot add student.");
            } else {

                input.nextLine();
                System.out.print("Enter name: ");
                String name = input.nextLine();

                System.out.print("Enter age: ");
                int age = input.nextInt();

                System.out.print("Enter score: ");
                double score = input.nextDouble();

                students.add(new Student(newId, name, age, score));
                System.out.println("Student added.");
            }

        } else if (choice == 2) {

            System.out.print("Enter ID to update: ");
            int id = input.nextInt();

            boolean found = false;

            for (Student s : students) {
                if (s.getId() == id) {
                    System.out.print("Enter new score: ");
                    double newScore = input.nextDouble();
                    s.setScore(newScore);
                    found = true;
                    System.out.println("Score updated.");
                    break;
                }
            }

            if (!found) {
                System.out.println("Student not found.");
            }
        }

        
        try {
            PrintWriter writer = new PrintWriter(fileName);

            for (Student s : students) {
                writer.println(s.getId() + " " +
                               s.getName() + " " +
                               s.getAge() + " " +
                               s.getScore());
            }

            writer.close();
            System.out.println("Data saved successfully.");

        } catch (Exception e) {
            System.out.println("Error saving file.");
        }

        input.close();
    }
}
