/**
 * InvalidCourseException.java
 *
 * A custom checked exception used throughout the application to signal
 * invalid course data (empty fields, bad unit values, duplicate codes,
 * malformed save-file lines, etc.). Using a dedicated exception type
 * keeps error handling meaningful instead of relying only on generic
 * exceptions.
 */
public class InvalidCourseException extends Exception {
    public InvalidCourseException(String message) {
        super(message);
    }
}
