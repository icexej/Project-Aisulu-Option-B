import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        System.out.println("Type HELP for instruction.");

        Scanner scanner = new Scanner(System.in);

        // Хранит prereqs для каждого курса
        HashMap<String, HashSet<String>> prereqs = new HashMap<>();

        // Хранит completed курсы для каждого студента
        HashMap<String, HashSet<String>> completed = new HashMap<>();

        while (true) {

            System.out.print("> ");
            String input = scanner.nextLine();

            if (input.trim().isEmpty()) continue;

            String[] parts = input.split(" ");
            String command = parts[0];

            // EXIT
            if (command.equalsIgnoreCase("EXIT")) {
                System.out.println("Goodbye!");
                break;
            }

            // ADD_COURSE
            if (command.equalsIgnoreCase("ADD_COURSE")) {

                if (parts.length < 2) {
                    System.out.println("Usage: ADD_COURSE <course>");
                    continue;
                }

                String course = parts[1];

                prereqs.putIfAbsent(course, new HashSet<>());

                System.out.println("Course added: " + course);
                continue;
            }

            // ADD_PREREQ
            if (command.equalsIgnoreCase("ADD_PREREQ")) {

                if (parts.length < 3) {
                    System.out.println("Usage: ADD_PREREQ <course> <prerequisite>");
                    continue;
                }

                String course = parts[1];
                String prereq = parts[2];

                prereqs.putIfAbsent(course, new HashSet<>());
                prereqs.get(course).add(prereq);

                System.out.println("Prerequisite added: " + prereq + " -> " + course);
                continue;
            }

            // COMPLETE
            if (command.equalsIgnoreCase("COMPLETE")) {

                if (parts.length < 3) {
                    System.out.println("Usage: COMPLETE <student> <course>");
                    continue;
                }

                String student = parts[1];
                String course = parts[2];

                completed.putIfAbsent(student, new HashSet<>());
                completed.get(student).add(course);

                System.out.println(student + " completed " + course);
                continue;
            }

            // CAN_TAKE
            if (command.equalsIgnoreCase("CAN_TAKE")) {

                if (parts.length < 3) {
                    System.out.println("Usage: CAN_TAKE <student> <course>");
                    continue;
                }

                String student = parts[1];
                String course = parts[2];

                HashSet<String> coursePrereqs = prereqs.get(course);

                if (coursePrereqs == null || coursePrereqs.isEmpty()) {
                    System.out.println("YES");
                    continue;
                }

                HashSet<String> studentCompleted = completed.get(student);

                if (studentCompleted == null) {
                    System.out.println("NO");
                    continue;
                }

                boolean canTake = true;

                for (String prereq : coursePrereqs) {
                    if (!studentCompleted.contains(prereq)) {
                        canTake = false;
                        break;
                    }
                }

                if (canTake) {
                    System.out.println("YES");
                } else {
                    System.out.println("NO");
                }

                continue;
            }

            // DONE
            if (command.equalsIgnoreCase("DONE")) {

                if (parts.length < 2) {
                    System.out.println("Usage: DONE <student>");
                    continue;
                }

                String student = parts[1];

                HashSet<String> studentCompleted = completed.get(student);

                if (studentCompleted == null) {
                    System.out.println("No record");
                } else {
                    System.out.println("Completed courses: " + studentCompleted);
                }

                continue;
            }

            // PREREQS
            if (command.equalsIgnoreCase("PREREQS")) {

                if (parts.length < 2) {
                    System.out.println("Usage: PREREQS <course>");
                    continue;
                }

                String course = parts[1];

                if (!prereqs.containsKey(course)) {
                    System.out.println("Course not found");
                    continue;
                }

                HashSet<String> coursePrereqs = prereqs.get(course);

                if (coursePrereqs.isEmpty()) {
                    System.out.println("No prerequisites");
                } else {
                    System.out.println("Prerequisites: " + coursePrereqs);
                }

                continue;
            }

            // HELP
            if (command.equalsIgnoreCase("HELP")) {
                System.out.println("*** Available commands ***");
                System.out.println("ADD_COURSE <course> (Adds a new course to the system.)");
                System.out.println("ADD_PREREQ <course> <prerequisite> (Adds a prerequisite to the course.)");
                System.out.println("COMPLETE <student> <course> (It indicates that the student has completed the course.)");
                System.out.println("CAN_TAKE <student> <course> (Checks whether a student can take a course.)");
                System.out.println("DONE <student> (Shows all completed courses for the student.)");
                System.out.println("PREREQS <course> (Shows the prerequisite of the course.)");
                System.out.println("EXIT (Terminates the program.)");
                continue;
            }

            System.out.println("Unknown command. Type HELP.");
        }

        scanner.close();
    }
}