import java.util.HashMap;
import java.util.HashSet;
import java.util.Scanner;

public class Main {

    // Checking for a valid name (letters, numbers, _)
    static boolean isValidName(String name) {
        return name != null && name.matches("[A-Za-z0-9_]+");
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        // course -> prereqs
        HashMap<String, HashSet<String>> prereqs = new HashMap<>();

        // student -> completed courses
        HashMap<String, HashSet<String>> completed = new HashMap<>();

        System.out.println("Type HELP for instruction.");

        while (true) {

            System.out.print("> ");
            String input = scanner.nextLine().trim();

            if (input.isEmpty()) continue;

            String[] parts = input.split("\\s+");
            String command = parts[0];

            //  HELP
            if (command.equalsIgnoreCase("HELP")) {
                System.out.println("*** Available commands ***");
                System.out.println("ADD_COURSE <C> (Adds a new course to the system.)");
                System.out.println("ADD_PREREQ <C> <P> (Adds a prerequisite to the course.)");
                System.out.println("PREREQS <C> (Shows the prerequisite of the course.)");
                System.out.println("COMPLETE <student> <C> (It indicates that the student has completed the course.)");
                System.out.println("DONE <student> (Shows all completed courses for the student.)" );
                System.out.println("CAN_TAKE <student> <C> (Checks whether a student can take a course.)");
                System.out.println("EXIT (Terminates the program.)");
                System.out.println("TEST_TIME");
                continue;
            }

            //  EXIT
            if (command.equalsIgnoreCase("EXIT")) {
                System.out.println("Goodbye!");
                break;
            }

            // TEST_TIME
            if (command.equalsIgnoreCase("TEST_TIME")) {

                long start = System.nanoTime();

                for (int i = 0; i < 100000; i++) {
                    prereqs.containsKey("CS101");
                }

                long end = System.nanoTime();

                System.out.println("Time for 100000 lookups: " + (end - start) + " ns");

                continue;
            }

            //  ADD_COURSE
            if (command.equalsIgnoreCase("ADD_COURSE")) {

                if (parts.length < 2 || !isValidName(parts[1])) {
                    System.out.println("Invalid course name");
                    continue;
                }

                String course = parts[1];

                boolean existed = prereqs.containsKey(course);

                prereqs.putIfAbsent(course, new HashSet<>());

                if (!existed) {
                    System.out.println("Added course: " + course);
                } else {
                    System.out.println("Course already exists: " + course);
                }

                continue;
            }

            //  ADD_PREREQ
            if (command.equalsIgnoreCase("ADD_PREREQ")) {

                if (parts.length < 3 ||
                        !isValidName(parts[1]) ||
                        !isValidName(parts[2])) {
                    System.out.println("Invalid identifiers");
                    continue;
                }

                String course = parts[1];
                String prereq = parts[2];

                if (course.equals(prereq)) {
                    System.out.println("A course cannot be its own prerequisite");
                    continue;
                }

                prereqs.putIfAbsent(course, new HashSet<>());
                prereqs.putIfAbsent(prereq, new HashSet<>());

                if (prereqs.get(prereq).contains(course)) {
                    System.out.println("Warning: Potential cycle");
                }

                prereqs.get(course).add(prereq);

                System.out.println("Added prereq: " + prereq + " -> " + course);

                continue;
            }

            //  PREREQS
            if (command.equalsIgnoreCase("PREREQS")) {

                if (parts.length < 2 || !isValidName(parts[1])) {
                    System.out.println("Invalid course name");
                    continue;
                }

                String course = parts[1];

                if (!prereqs.containsKey(course)) {
                    System.out.println("Course not found");
                } else {
                    System.out.println("Prereqs for " + course + ": " + prereqs.get(course));
                }

                continue;
            }

            //  COMPLETE
            if (command.equalsIgnoreCase("COMPLETE")) {

                if (parts.length < 3 ||
                        !isValidName(parts[1]) ||
                        !isValidName(parts[2])) {
                    System.out.println("Invalid identifiers");
                    continue;
                }

                String student = parts[1];
                String course = parts[2];

                completed.putIfAbsent(student, new HashSet<>());
                completed.get(student).add(course);

                System.out.println(student + " completed " + course);

                continue;
            }

            //  DONE
            if (command.equalsIgnoreCase("DONE")) {

                if (parts.length < 2 || !isValidName(parts[1])) {
                    System.out.println("Invalid student name");
                    continue;
                }

                String student = parts[1];

                if (!completed.containsKey(student)) {
                    System.out.println("No record");
                } else {
                    System.out.println(completed.get(student));
                }

                continue;
            }

            //  CAN_TAKE
            if (command.equalsIgnoreCase("CAN_TAKE")) {

                if (parts.length < 3 ||
                        !isValidName(parts[1]) ||
                        !isValidName(parts[2])) {
                    System.out.println("Invalid identifiers");
                    continue;
                }

                String student = parts[1];
                String course = parts[2];

                HashSet<String> coursePrereqs = prereqs.get(course);

                // If the course is unknown or has no prereqs → YES
                if (coursePrereqs == null || coursePrereqs.isEmpty()) {
                    System.out.println("YES");
                    continue;
                }

                HashSet<String> studentCompleted =
                        completed.getOrDefault(student, new HashSet<>());

                boolean canTake = true;

                // We check each prerequisite
                for (String p : coursePrereqs) {
                    if (!studentCompleted.contains(p)) {
                        canTake = false;
                        break;
                    }
                }

                System.out.println(canTake ? "YES" : "NO");
                continue;
            }

            System.out.println("Unknown command");
        }

        scanner.close();
    }
}