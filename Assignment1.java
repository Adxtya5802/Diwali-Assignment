import java.io.*;
import java.util.*;

class LowAttendanceException extends Exception{
    public LowAttendanceException(String message){
        super(message);
    }
}

class Student implements Serializable{
     private int rollno;
     private String sname;
     private String course;
     private double attendance_percentage;
     private double score;
    //  Default Constructor

     Student(){

     }

     //Parameterised Constructor
     Student(int rollno,String sname,String course,double attendance_percentage,double score){
        this.rollno=rollno;
        this.sname=sname;
        this.course=course;
        this.attendance_percentage=attendance_percentage;
        this.score=score;

     }
     //method for the calculation of grades

     String calculateGrade() throws LowAttendanceException {
        if(attendance_percentage<60)
        throw new LowAttendanceException("Attendance is low for the students"+sname);

        if (score>90) return "A";
        else if (score>80) return "B";
        else if(score>70) return "C";
        else if (score > 60) return "D";
        
     }





}