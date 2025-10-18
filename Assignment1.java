
import java.io.*;
import java.util.*;

class LowAttendanceException extends Exception {

    public LowAttendanceException(String message) {
        super(message);
    }
}

class Student implements Serializable {

    int rollno;
    String sname;
    String course;
    double attendance_percentage;
    double score;

    Student() {
    }

    Student(int rollno, String sname, String course, double attendance_percentage, double score) {
        this.rollno = rollno;
        this.sname = sname;
        this.course = course;
        this.attendance_percentage = attendance_percentage;
        this.score = score;
    }

    String calculateGrade() throws LowAttendanceException {
        if (attendance_percentage < 60) {
            throw new LowAttendanceException("Attendance is low for the student: " + sname);
        }

        if (score >= 90) {
            return "A";
        } else if (score >= 80) {
            return "B";
        } else if (score >= 70) {
            return "C";
        } else if (score >= 60) {
            return "D";
        } else {
            return "E";
        }
    }

    public String toString() {
        return rollno + " " + sname + " " + course + " " + attendance_percentage + "% " + score + " ";
    }
}

public class StudentTest {

    public static void main(String[] args) throws Exception {
        List<Student> students = Arrays.asList(
                new Student(1, "Aditya", "Civil", 87, 91),
                new Student(2, "Antara", "IT", 88, 93),
                new Student(3, "Rudra", "CS", 86, 94),
                new Student(4, "Om", "CS", 82, 92),
                new Student(5, "Nimitesh", "IT", 61, 87),
                new Student(6, "Vaibhav", "EE", 87, 70),
                new Student(7, "Prajwal", "CS", 95, 95),
                new Student(8, "Ghanshyam", "EE", 59, 82),
                new Student(9, "Jaykishan", "EE", 88, 90),
                new Student(10, "Om", "ME", 66, 78)
        );

        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream("student.dat"));
        for (Student s : students) {
            oos.writeObject(s);
        }
        oos.close();

        TreeSet<Student> sorted = new TreeSet<>(
                (s1, s2) -> Double.compare(s2.attendance_percentage, s1.attendance_percentage)
        );
        sorted.addAll(students);

        for (Student s : sorted) {
            try {
                System.out.println(s + "Grade: " + s.calculateGrade());
            } catch (LowAttendanceException e) {
                System.out.println(e.getMessage());
            }
        }
    }
}
