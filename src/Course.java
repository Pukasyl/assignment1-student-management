/**
 * Represents a course that contains an array of Student objects.
 * This is composition: a Course "has" students.
 */
public class Course {

    private String courseName;
    private String instructor;
    private Student[] students;

    /**
     * @param courseName name of the course
     * @param instructor instructor's name
     * @param size       maximum number of students (must be positive)
     */
    public Course(String courseName, String instructor, int size) {
        if (courseName == null || courseName.trim().isEmpty()) {
            throw new IllegalArgumentException("Course name must not be empty.");
        }
        if (instructor == null || instructor.trim().isEmpty()) {
            throw new IllegalArgumentException("Instructor name must not be empty.");
        }
        if (size <= 0) {
            throw new IllegalArgumentException("Array size must be positive, got: " + size);
        }
        this.courseName = courseName.trim();
        this.instructor = instructor.trim();
        this.students = new Student[size];
    }

    // ---------- Getters ----------

    public String getCourseName() {
        return courseName;
    }

    public String getInstructor() {
        return instructor;
    }

    public int getCapacity() {
        return students.length;
    }

    /**
     * @return number of non-null students currently enrolled
     */
    public int getStudentCount() {
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                count++;
            }
        }
        return count;
    }

    // ---------- Required methods ----------

    /**
     * Inserts a student at the given index.
     *
     * @return true if the student was added, false if the input was invalid
     */
    public boolean addStudent(Student s, int index) {
        if (s == null) {
            System.out.println("Error: cannot add a null student.");
            return false;
        }
        if (index < 0 || index >= students.length) {
            System.out.println("Error: index " + index + " is out of range [0, "
                    + (students.length - 1) + "].");
            return false;
        }
        if (students[index] != null) {
            System.out.println("Error: slot " + index + " is already occupied by "
                    + students[index].getName() + ".");
            return false;
        }
        students[index] = s;
        return true;
    }

    /**
     * @return average GPA of enrolled students, or 0.0 if the course is empty
     */
    public double courseAverageGPA() {
        double sum = 0.0;
        int count = 0;
        for (Student s : students) {
            if (s != null) {
                sum += s.getGpa();
                count++;
            }
        }
        return count == 0 ? 0.0 : sum / count;
    }

    /**
     * @return the student with the most credits, or null if the course is empty
     */
    public Student highestCreditStudent() {
        Student best = null;
        for (Student s : students) {
            if (s != null && (best == null || s.getCredits() > best.getCredits())) {
                best = s;
            }
        }
        return best;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Course{name='").append(courseName)
          .append("', instructor='").append(instructor)
          .append("', enrolled=").append(getStudentCount())
          .append("/").append(students.length)
          .append(", averageGPA=").append(String.format("%.2f", courseAverageGPA()))
          .append("}");
        for (Student s : students) {
            if (s != null) {
                sb.append("\n  - ").append(s.getName());
            }
        }
        return sb.toString();
    }
}
