package com.bootcamp.onlineschool.model;
import java.util.Map;
import java.util.HashMap;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;

import static org.junit.jupiter.api.Assertions.*;

import java.beans.Transient;

/**
 * JUnit tests for Student class
 * Demonstrates:
 * - Test setup with @BeforeEach
 * - Assertions (assertEquals, assertTrue, assertThrows, etc.)
 * - Test naming conventions
 * - Test organization
 */
@DisplayName("Student Class Tests")
public class StudentTest {
    
    private Student student;
    
    @BeforeEach
    public void setUp() {
        student = new Student("STU001", "John Doe", "john@school.edu",21);
    }
    
    @Test
    @DisplayName("Should create student with valid data")
    public void testStudentCreation() {
        assertNotNull(student);
        assertEquals("STU001", student.getStudentId());
        assertEquals("John Doe", student.getName());
        assertEquals("john@school.edu", student.getEmail());
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should validate email format")
    public void testEmailValidation() {
        assertTrue(student.isValidEmail());
        
        Student invalidStudent = new Student("STU002", "Jane Doe", "invalid-email",20);
        assertFalse(invalidStudent.isValidEmail());
    }
    
    @Test
    @DisplayName("Should set and get GPA correctly")
    public void testGpaSetterGetter() {
        student.setGpa(3.5);
        assertEquals(3.5, student.getGpa());
        
        student.setGpa(4.0);
        assertEquals(4.0, student.getGpa());
        
        student.setGpa(0.0);
        assertEquals(0.0, student.getGpa());
    }
    
    @Test
    @DisplayName("Should throw exception for invalid GPA")
    public void testInvalidGpa() {
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(4.5));
        assertThrows(IllegalArgumentException.class, () -> student.setGpa(-1.0));
    }
    
    @Test
    @DisplayName("Should update student information")
    public void testUpdateStudentInfo() {
        student.setName("Jane Doe");
        student.setEmail("jane@school.edu");
        
        assertEquals("Jane Doe", student.getName());
        assertEquals("jane@school.edu", student.getEmail());
    }
    
    @Test
    @DisplayName("Should generate correct toString representation")
    public void testToString() {
        student.setGpa(3.8);
        String result = student.toString();
        
        assertTrue(result.contains("STU001"));
        assertTrue(result.contains("John Doe"));
        assertTrue(result.contains("john@school.edu"));
        assertTrue(result.contains("3.80"));
    }
    
    @Test
    @DisplayName("Should compare students by ID")
    public void testEqualsAndHashCode() {
        Student student2 = new Student("STU001", "Different Name", "different@school.edu",22);
        Student student3 = new Student("STU002", "John Doe", "john@school.edu",21);
        
        assertEquals(student, student2);
        assertNotEquals(student, student3);
        assertEquals(student.hashCode(), student2.hashCode());
    }

    @Test
    void testValidAges(){
        int[] validAges ={16 ,50,100};
        for (int age :validAges){
            Student s = new Student (
                 "STU100", "Test Student",
            "test@school.edu", age 
            );
            assertEquals(age, s.getAge());
        }
    }

        @Test 
        void testInvalidAges(){
            int[] invalidAges = {15,101,-15};
            for(int age : invalidAges){
             assertThrows(
                IllegalArgumentException.class,
                ()-> new Student(
                      "STU100", "Test Student",
                "test@school.edu", age
                )
             );
        }
        }

        @Test 
        void testSetValidAge(){
            student.setAge(25);
            assertEquals(25 , student.getAge());

        }

     @Test 
     void testSetInvalidAge(){
        int oldAge = student.getAge();

        assertThrows(
            IllegalArgumentException.class,
            ()-> student.setAge(15)

        );
        assertEquals( oldAge,student.getAge());
     }


     @Test
     void testConstructorWithGpaAndAge() {
     Student s = new Student(
        "STU100", "Test Student",
        "test@school.edu", 3.5, 22
    );

    assertEquals(22, s.getAge());
    assertEquals(3.5, s.getGpa(), 0.001);

    assertThrows(
        IllegalArgumentException.class,
        () -> new Student(
            "STU100", "Test Student",
            "test@school.edu", 3.5, 101
        )
    );
}

     @Test
void testToStringContainsAge() {
    student.setAge(21);

    assertTrue(student.toString().contains("age=21"));
}

@Test
void testValidSchoolEmail() {
    student.setEmail("john@school.edu");
    assertTrue(student.isValidEmail());

    student.setEmail("john.doe@school.edu");
    assertTrue(student.isValidEmail());
}

@Test
void testInvalidEmailDomain() {
    student.setEmail("john@gmail.com");
    assertFalse(student.isValidEmail());

    student.setEmail("john@school.com");
    assertFalse(student.isValidEmail());
}


@Test
void testMalformedEmail() {
    String[] invalidEmails = {
        "@school.edu",
        "john@@school.edu",
        "john doe@school.edu",
        "invalid-email",
        ""
    };

    for (String email : invalidEmails) {
        student.setEmail(email);
        assertFalse(student.isValidEmail());
    }
}

@Test
void testNullEmail() {
    student.setEmail(null);
    assertFalse(student.isValidEmail());
}



@Test
void testEnrollInCourse() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    Course course = new Course("CS101", "Java", 3);

    student.enrollInCourse(course);

    assertEquals(1, student.getEnrolledCourses().size());
    assertTrue(student.getEnrolledCourses().contains(course));
}

@Test
void testDuplicateEnrollment() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    Course c1 = new Course("CS101", "Java", 3);
    Course c2 = new Course("CS101", "Java", 3);

    student.enrollInCourse(c1);
    student.enrollInCourse(c2);

    assertEquals(1, student.getEnrolledCourses().size());
}

@Test
void testDropCourse() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    Course course = new Course("CS101", "Java", 3);

    student.enrollInCourse(course);
    student.dropCourse("CS101");

    assertTrue(student.getEnrolledCourses().isEmpty());
}

@Test
void testDropNonExistentCourse() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    student.enrollInCourse(
        new Course("CS101", "Java", 3)
    );

    student.dropCourse("CS999");

    assertEquals(1, student.getEnrolledCourses().size());
}

@Test
void testTotalCredits() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    student.enrollInCourse(new Course("CS101", "Java", 3));
    student.enrollInCourse(new Course("CS102", "Database", 4));
    student.enrollInCourse(new Course("CS103", "Networks", 3));

    assertEquals(10, student.getTotalCredits());

    student.dropCourse("CS102");

    assertEquals(6, student.getTotalCredits());
}

@Test
void testEmptyEnrollment() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    assertTrue(student.getEnrolledCourses().isEmpty());
    assertEquals(0, student.getTotalCredits());
}

@Test
void testEnrollNullCourse() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    assertThrows(
        IllegalArgumentException.class,
        () -> student.enrollInCourse(null)
    );
}

@Test
void testDefensiveCopy() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    student.enrollInCourse(
        new Course("CS101", "Java", 3)
    );

    student.getEnrolledCourses().clear();

    assertEquals(1, student.getEnrolledCourses().size());
}


@Test
void testPerfectGpa() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    Map<Course, String> grades = new HashMap<>();

    grades.put(new Course("CS101", "Java", 3), "A");
    grades.put(new Course("CS102", "Database", 4), "A");

    assertEquals(4.0, student.calculateGpa(grades), 0.001);
}

@Test
void testMixedGrades() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    Map<Course, String> grades = new HashMap<>();

    grades.put(new Course("CS101", "Java", 3), "A");
    grades.put(new Course("CS102", "Database", 4), "B");
    grades.put(new Course("CS103", "Networks", 3), "C");

    assertEquals(3.0, student.calculateGpa(grades), 0.001);
}

@Test
void testDifferentCredits() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    Map<Course, String> grades = new HashMap<>();

    grades.put(new Course("CS101", "Java", 2), "A");
    grades.put(new Course("CS102", "Database", 6), "B");

    assertEquals(3.25, student.calculateGpa(grades), 0.001);
}

@Test
void testInvalidGrade() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    Map<Course, String> grades = new HashMap<>();

    grades.put(new Course("CS101", "Java", 3), "A");
    grades.put(new Course("CS102", "Database", 4), "X");

    assertEquals(4.0, student.calculateGpa(grades), 0.001);
}

@Test
void testEmptyGrades() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    Map<Course, String> grades = new HashMap<>();

    assertEquals(0.0, student.calculateGpa(grades), 0.001);
}

@Test
void testFailedCourse() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    Map<Course, String> grades = new HashMap<>();

    grades.put(new Course("CS101", "Java", 3), "A");
    grades.put(new Course("CS102", "Database", 3), "F");

    assertEquals(2.0, student.calculateGpa(grades), 0.001);
}

@Test
void testGpaAutomaticallyUpdated() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    Map<Course, String> grades = new HashMap<>();

    grades.put(new Course("CS101", "Java", 3), "B");

    student.calculateGpa(grades);

    assertEquals(3.0, student.getGpa(), 0.001);
}

@Test
void testNullGrades() {
    Student student = new Student(
        "S001", "Alice", "alice@school.edu", 21
    );

    assertEquals(0.0, student.calculateGpa(null), 0.001);
}


    }





