import java.io.IOException;
import java.util.Scanner;

/**
 * Main.java
 *
 * Entry point for the Student Course Management System.
 * Presents a text-based menu, reads user choices, validates input,
 * and delegates the real work to CourseManager / Course.
 */
public class Main {

    private static final Scanner scanner = new Scanner(System.in);
    private static final CourseManager manager = new CourseManager();

    public static void main(String[] args) {
        System.out.println("=====================================================");
        System.out.println(" STUDENT COURSE MANAGEMENT SYSTEM - COS 201 (Programming I)");
        System.out.println("=====================================================");
        runMenu();
        System.out.println("Goodbye! Thanks for using the Student Course Management System.");
    }

    /**
     * Displays the menu and processes exactly one choice, then loops
     * (iteration) until the user chooses to exit.
     */
    private static void runMenu() {
        boolean running = true;
        while (running) {
            printMenu();
            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    handleAddCourse();
                    break;
                case "2":
                    manager.displayAll();
                    break;
                case "3":
                    handleSearch();
                    break;
                case "4":
                    handleTotalUnits();
                    break;
                case "5":
                    handleSave();
                    break;
                case "6":
                    handleLoad();
                    break;
                case "7":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Please enter a number between 1 and 7.");
            }
        }
    }

    private static void printMenu() {
        System.out.println("\n--------------- MENU ---------------");
        System.out.println("1. Add Course");
        System.out.println("2. View All Courses");
        System.out.println("3. Search Course by Code");
        System.out.println("4. Compute Total Units");
        System.out.println("5. Save to File");
        System.out.println("6. Load from File");
        System.out.println("7. Exit Program");
        System.out.print("Enter your choice: ");
    }

    private static void handleAddCourse() {
        try {
            System.out.print("Enter course code (e.g. COS201): ");
            String code = scanner.nextLine();

            System.out.print("Enter course title (e.g. Programming I): ");
            String title = scanner.nextLine();

            System.out.print("Enter number of units (1-10): ");
            String unitsInput = scanner.nextLine();

            int units;
            try {
                units = Integer.parseInt(unitsInput.trim());
            } catch (NumberFormatException e) {
                throw new InvalidCourseException("Units must be a whole number, e.g. 3.");
            }

            Course course = new Course(code, title, units);
            manager.addCourse(course);
            System.out.println("Course added successfully: " + course);

        } catch (InvalidCourseException e) {
            System.out.println("Could not add course - " + e.getMessage());
        }
    }

    private static void handleSearch() {
        System.out.print("Enter course code to search for: ");
        String code = scanner.nextLine();
        Course found = manager.findByCode(code);
        if (found != null) {
            System.out.println("Course found: " + found);
        } else {
            System.out.println("No course found with code '" + code.trim().toUpperCase() + "'.");
        }
    }

    private static void handleTotalUnits() {
        if (manager.isEmpty()) {
            System.out.println("No courses have been added yet.");
            return;
        }
        int total = manager.computeTotalUnits();
        System.out.println("Total units across all courses: " + total);
    }

    private static void handleSave() {
        System.out.print("Enter filename to save to (leave blank for default 'courses.txt'): ");
        String filename = scanner.nextLine();
        try {
            manager.saveToFile(filename);
        } catch (IOException e) {
            System.out.println("Error saving file: " + e.getMessage());
        }
    }

    private static void handleLoad() {
        System.out.print("Enter filename to load from (leave blank for default 'courses.txt'): ");
        String filename = scanner.nextLine();
        try {
            manager.loadFromFile(filename);
        } catch (IOException e) {
            System.out.println("Error loading file: " + e.getMessage()
                    + " (Make sure the file exists and has been saved before.)");
        }
    }
}
