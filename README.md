# Student Course Management System — COS 201 Lab Assessment

A console-based Java application for recording and managing a semester's courses.

## Files
- `Course.java` — models a single course (code, title, units)
- `InvalidCourseException.java` — custom exception for invalid course data
- `CourseManager.java` — stores courses in an ArrayList; add, display, recursive
  search, recursive total-units, save/load to file
- `Main.java` — the console menu and user input handling

## How to compile and run

From this folder, using a JDK (Java 17+ recommended):

```
javac *.java
java Main
```

## Menu options
1. Add Course
2. View All Courses
3. Search Course by Code
4. Compute Total Units
5. Save to File
6. Load from File
7. Exit Program

Saved course data is stored as plain comma-separated text (e.g. `courses.txt`),
one course per line: `CODE,Title,Units`.

## Notes
- Course codes are automatically upper-cased and trimmed, so `cos201` and
  `COS201 ` are treated as the same course.
- Duplicate course codes are rejected when adding a new course.
- Searching and total-units calculation are implemented recursively
  (see `CourseManager.recursiveSearch` and `CourseManager.recursiveSumUnits`).
- Malformed lines in a save file are skipped (with a message) rather than
  crashing the load process.
