/**
 * Driver program for the Student Management System.
 */
public class Main {

    /**
     * Part 2: returns the student with the highest GPA (null if array is empty).
     */
    public static Student getTopStudent(Student[] arr) {
        Student top = null;
        if (arr == null) {
            return null;
        }
        for (Student s : arr) {
            if (s != null && (top == null || s.getGpa() > top.getGpa())) {
                top = s;
            }
        }
        return top;
    }

    /**
     * Part 2: counts students with GPA >= 3.5.
     */
    public static int countHonors(Student[] arr) {
        int count = 0;
        if (arr == null) {
            return 0;
        }
        for (Student s : arr) {
            if (s != null && s.isHonors()) {
                count++;
            }
        }
        return count;
    }

    /**
     * Part 2: sums credits of all students.
     */
    public static int totalCredits(Student[] arr) {
        int total = 0;
        if (arr == null) {
            return 0;
        }
        for (Student s : arr) {
            if (s != null) {
                total += s.getCredits();
            }
        }
        return total;
    }

    public static void main(String[] args) {
        // ---------- Part 1: create students ----------
        Student s1 = new Student("Aigerim Nurlanova", "S1001", "Computer Science");
        Student s2 = new Student("Daniyar Sarsen", "S1002", "Software Engineering");
        Student s3 = new Student("Madina Omarova", "S1003", "Data Science");
        Student s4 = new Student("Timur Akhmetov", "S1004", "Cybersecurity");
        Student s5 = new Student("Aruzhan Bekova", "S1005", "Computer Science");

        System.out.println("=== Students right after creation ===");
        System.out.println(s1);
        System.out.println(s2);

        // ---------- Modify GPAs and credits ----------
        s1.updateGPA(3.8);
        s1.addCredits(60);

        s2.updateGPA(3.2);
        s2.addCredits(45);

        s3.updateGPA(3.5);
        s3.addCredits(75);

        s4.updateGPA(2.9);
        s4.addCredits(30);
        s4.addCredits(12);

        s5.updateGPA(3.95);
        s5.addCredits(90);

        System.out.println("\n=== Students after updates ===");
        Student[] allStudents = {s1, s2, s3, s4, s5};
        for (Student s : allStudents) {
            System.out.println(s);
        }

        // ---------- Error handling demo ----------
        System.out.println("\n=== Error handling demo ===");
        try {
            s1.updateGPA(5.0);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }
        try {
            s1.addCredits(-10);
        } catch (IllegalArgumentException e) {
            System.out.println("Caught: " + e.getMessage());
        }

        // ---------- Course ----------
        Course course = new Course("Object-Oriented Programming", "Dr. Kassymov", 4);
        course.addStudent(s1, 0);
        course.addStudent(s2, 1);
        course.addStudent(s3, 2);
        course.addStudent(s4, 7);   // invalid index -> error message
        course.addStudent(s4, 3);   // valid
        course.addStudent(s5, 3);   // slot already taken -> error message

        System.out.println("\n=== Course summary ===");
        System.out.println(course);

        Student best = course.highestCreditStudent();
        System.out.println("\nHighest-credit student in course: "
                + (best != null ? best.getName() + " (" + best.getCredits() + " credits)" : "none"));
        System.out.printf("Course average GPA: %.2f%n", course.courseAverageGPA());

        // ---------- Part 2: array processing ----------
        System.out.println("\n=== Student array processing ===");
        Student top = getTopStudent(allStudents);
        System.out.println("Top student (highest GPA): "
                + (top != null ? top.getName() + " (GPA " + top.getGpa() + ")" : "none"));
        System.out.println("Number of honors students: " + countHonors(allStudents));
        System.out.println("Total credits earned: " + totalCredits(allStudents));
    }
}
