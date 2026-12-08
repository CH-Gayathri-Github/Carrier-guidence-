/**
 * Student.java
 * Model class representing a Student entity.
 * Demonstrates encapsulation (OOP principle).
 */
public class Student {
    private int studentId;
    private String name;
    private String email;
    private String phone;
    private String educationLevel;
    private String interestArea;

    public Student() {
    }

    public Student(String name, String email, String phone, String educationLevel, String interestArea) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.educationLevel = educationLevel;
        this.interestArea = interestArea;
    }

    public int getStudentId() {
        return studentId;
    }

    public void setStudentId(int studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getEducationLevel() {
        return educationLevel;
    }

    public void setEducationLevel(String educationLevel) {
        this.educationLevel = educationLevel;
    }

    public String getInterestArea() {
        return interestArea;
    }

    public void setInterestArea(String interestArea) {
        this.interestArea = interestArea;
    }

    @Override
    public String toString() {
        return String.format(
                "ID: %-4d | Name: %-20s | Email: %-25s | Education: %-15s | Interest: %s",
                studentId, name, email, educationLevel, interestArea);
    }
}
