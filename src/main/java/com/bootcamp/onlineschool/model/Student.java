package com.bootcamp.onlineschool.model;
import java.util.Map;
import java.util.Objects;
import java.util.List;
import java.util.ArrayList;

/**
 * Student class demonstrating:
 * - Encapsulation (private fields, public getters/setters)
 * - Constructor overloading
 * - toString() method
 * - equals() and hashCode() methods
 */
public class Student {
    private String studentId;
    private String name;
    private String email;
    private double gpa;
    private int age ;
    private final List<Course> enrolledCourses = new ArrayList<>();
    
    // Constructor with required fields
    public Student(String studentId, String name, String email, int age) {
        this(studentId , name , email,0.0,age);
    }
    
    // Constructor with all fields
    public Student(String studentId, String name, String email, double gpa, int age ) {
        this.studentId = studentId;
        this.name = name;
        this.email = email;
        this.gpa = gpa;
        setAge(age);
        
    }
    
    // Getters and Setters
    public String getStudentId() {
        return studentId;
    }
    
    public void setStudentId(String studentId) {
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
    
    public double getGpa() {
        return gpa;
    }
    
    public void setGpa(double gpa) {
        if (gpa >= 0.0 && gpa <= 4.0) {
            this.gpa = gpa;
        } else {
            throw new IllegalArgumentException("GPA must be between 0.0 and 4.0");
        }
    }

    public int getAge(){
        return age;
    }

    public void setAge( int age ){
        if(age<16 || age>100){
            throw new IllegalArgumentException(
                "Age must be between 16 and 100"
            );
        }
        this.age = age;
            }

    
    // Validate email format
    public boolean isValidEmail() {
    return email != null &&
           email.matches("[^@\\s]+@school\\.edu");
    }
    @Override
    public String toString() {
        return String.format("Student{id='%s', name='%s', email='%s', gpa=%.2f, age=%d}", 
                studentId, name, email, gpa , age);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(studentId, student.studentId);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(studentId);
    }

    public void enrollInCourse(Course course) {
    if (course == null) {
        throw new IllegalArgumentException("Course cannot be null");
    }

    if (!enrolledCourses.contains(course)) {
        enrolledCourses.add(course);
    }
}

public void dropCourse(String courseId) {
    enrolledCourses.removeIf(
        course -> java.util.Objects.equals(
            course.getCourseId(), courseId
        )
    );
}

public List<Course> getEnrolledCourses() {
    return new ArrayList<>(enrolledCourses);
}


public int getTotalCredits() {
    int total = 0;

    for (Course course : enrolledCourses) {
        total += course.getCredits();
    }

    return total;
}


/**
 * Calculates and updates the weighted GPA based on course grades.
 *
 * @param grades map of courses and their letter grades
 * @return the calculated GPA
 */

public double calculateGpa(Map<Course, String> grades) {

    if (grades == null || grades.isEmpty()) {
        this.gpa = 0.0;
        return this.gpa;
    }

    double totalPoints = 0.0;
    int totalCredits = 0;

    for (Map.Entry<Course, String> entry : grades.entrySet()) {

        Course course = entry.getKey();
        String grade = entry.getValue();

        if (course == null || grade == null) {
            continue;
        }

        double gradePoints;

        switch (grade) {
            case "A":
                gradePoints = 4.0;
                break;
            case "B":
                gradePoints = 3.0;
                break;
            case "C":
                gradePoints = 2.0;
                break;
            case "D":
                gradePoints = 1.0;
                break;
            case "F":
                gradePoints = 0.0;
                break;
            default:
                continue;
        }

        if (course.getCredits() <= 0) {
            continue;
        }

        totalPoints += gradePoints * course.getCredits();
        totalCredits += course.getCredits();
    }

    this.gpa = totalCredits == 0
        ? 0.0
        : totalPoints / totalCredits;

    return this.gpa;
}

}
