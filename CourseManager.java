import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * CourseManager.java
 *
 * Holds the internal collection of Course objects (an ArrayList) and
 * provides all the operations required by the assessment: adding,
 * displaying, searching (recursively), computing total units, and
 * saving/loading the list to and from a text file.
 */
public class CourseManager {

    private final List<Course> courses = new ArrayList<>();
    private static final String DEFAULT_FILE = "courses.txt";

    /**
     * Adds a new course, rejecting duplicate course codes.
     */
    public void addCourse(Course course) throws InvalidCourseException {
        if (findByCode(course.getCode()) != null) {
            throw new InvalidCourseException(
                    "A course with code " + course.getCode() + " already exists.");
        }
        courses.add(course);
    }

    /**
     * Displays every stored course. Uses a simple loop (iteration).
     */
    public void displayAll() {
        if (courses.isEmpty()) {
            System.out.println("No courses have been added yet.");
            return;
        }
        System.out.println("\n---------------------------------------------------");
        System.out.printf("%-10s %-30s %s%n", "CODE", "TITLE", "UNITS");
        System.out.println("---------------------------------------------------");
        for (Course c : courses) {
            System.out.println(c);
        }
        System.out.println("---------------------------------------------------");
        System.out.println("Total courses: " + courses.size());
    }

    /**
     * Public entry point for searching by code. Kicks off the
     * recursive search starting at index 0.
     */
    public Course findByCode(String code) {
        if (code == null) return null;
        return recursiveSearch(code.trim().toUpperCase(), 0);
    }

    /**
     * Recursive linear search through the course list.
     * Base case: index out of bounds -> not found (null).
     * Recursive case: check current index, otherwise move to index + 1.
     */
    private Course recursiveSearch(String code, int index) {
        if (index >= courses.size()) {
            return null; // base case: reached the end, not found
        }
        if (courses.get(index).getCode().equals(code)) {
            return courses.get(index); // base case: found it
        }
        return recursiveSearch(code, index + 1); // recursive step
    }

    /**
     * Recursively computes the total number of units across all
     * courses, demonstrating recursion as an alternative to a loop.
     */
    public int computeTotalUnits() {
        return recursiveSumUnits(0);
    }

    private int recursiveSumUnits(int index) {
        if (index >= courses.size()) {
            return 0; // base case
        }
        return courses.get(index).getUnits() + recursiveSumUnits(index + 1);
    }

    /**
     * Saves all courses to a text file, one course per line.
     */
    public void saveToFile(String filename) throws IOException {
        String path = (filename == null || filename.trim().isEmpty()) ? DEFAULT_FILE : filename.trim();
        try (FileWriter writer = new FileWriter(path)) {
            for (Course c : courses) {
                writer.write(c.toFileString());
                writer.write(System.lineSeparator());
            }
        }
        System.out.println("Saved " + courses.size() + " course(s) to '" + path + "'.");
    }

    /**
     * Loads courses from a text file, replacing the current in-memory
     * list. Skips malformed lines instead of crashing, reporting each
     * problem to the user.
     */
    public void loadFromFile(String filename) throws IOException {
        String path = (filename == null || filename.trim().isEmpty()) ? DEFAULT_FILE : filename.trim();
        List<Course> loaded = new ArrayList<>();
        int lineNumber = 0;
        try (BufferedReader reader = new BufferedReader(new FileReader(path))) {
            String line;
            while ((line = reader.readLine()) != null) {
                lineNumber++;
                if (line.trim().isEmpty()) continue;
                try {
                    loaded.add(Course.fromFileString(line));
                } catch (InvalidCourseException e) {
                    System.out.println("Skipping line " + lineNumber + ": " + e.getMessage());
                }
            }
        }
        courses.clear();
        courses.addAll(loaded);
        System.out.println("Loaded " + courses.size() + " course(s) from '" + path + "'.");
    }

    public boolean isEmpty() {
        return courses.isEmpty();
    }
}
