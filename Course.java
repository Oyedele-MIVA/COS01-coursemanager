/**
 * Course.java
 *
 * Represents a single course a student is registered for.
 * Demonstrates use of a class/object with private fields,
 * a constructor, getters, input validation, and a clean
 * string representation used when displaying or saving data.
 */
public class Course {

    private String code;   // e.g. COS201
    private String title;  // e.g. Programming I
    private int units;     // e.g. 3

    public Course(String code, String title, int units) throws InvalidCourseException {
        setCode(code);
        setTitle(title);
        setUnits(units);
    }

    // ---------- Getters ----------
    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getUnits() {
        return units;
    }

    // ---------- Setters (with basic validation / string processing) ----------
    public void setCode(String code) throws InvalidCourseException {
        if (code == null || code.trim().isEmpty()) {
            throw new InvalidCourseException("Course code cannot be empty.");
        }
        // trim whitespace and normalise casing to upper-case, e.g. "cos201" -> "COS201"
        this.code = code.trim().toUpperCase();
    }

    public void setTitle(String title) throws InvalidCourseException {
        if (title == null || title.trim().isEmpty()) {
            throw new InvalidCourseException("Course title cannot be empty.");
        }
        this.title = title.trim();
    }

    public void setUnits(int units) throws InvalidCourseException {
        if (units <= 0 || units > 10) {
            throw new InvalidCourseException("Units must be a whole number between 1 and 10.");
        }
        this.units = units;
    }

    /**
     * Converts this course into a single line of text that can be
     * written to a file, e.g.  COS201,Programming I,3
     */
    public String toFileString() {
        return code + "," + title + "," + units;
    }

    /**
     * Builds a Course object back from a line previously produced
     * by toFileString(). Used when loading data from disk.
     */
    public static Course fromFileString(String line) throws InvalidCourseException {
        String[] parts = line.split(",");
        if (parts.length != 3) {
            throw new InvalidCourseException("Malformed line in save file: " + line);
        }
        int units;
        try {
            units = Integer.parseInt(parts[2].trim());
        } catch (NumberFormatException e) {
            throw new InvalidCourseException("Invalid unit value in save file: " + parts[2]);
        }
        return new Course(parts[0], parts[1], units);
    }

    @Override
    public String toString() {
        return String.format("%-10s %-30s %d unit(s)", code, title, units);
    }
}
