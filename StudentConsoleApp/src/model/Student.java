package model;

import java.time.LocalDate;

public class Student {
    private String id;           
    private String fullName;     
    private LocalDate dob;      
    private String major;      
    private double gpa;        
    private String classCode;    

    public Student() {}

    public Student(String id, String fullName, LocalDate dob, String major, double gpa, String classCode) {
        this.id = id;
        this.fullName = fullName;
        this.dob = dob;
        this.major = major;
        this.gpa = gpa;
        this.classCode = classCode;
    }

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }
    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }
    public LocalDate getDob() { return dob; }
    public void setDob(LocalDate dob) { this.dob = dob; }
    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }
    public double getGpa() { return gpa; }
    public void setGpa(double gpa) { this.gpa = gpa; }
    public String getClassCode() { return classCode; }
    public void setClassCode(String classCode) { this.classCode = classCode; }

    public String toString() {
        return String.format("%s | %-25s | %s | %-4s | %4.2f | %s",
                id, fullName, dob, major, gpa, classCode);
    }
}
