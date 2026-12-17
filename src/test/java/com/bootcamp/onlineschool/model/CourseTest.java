
package com.bootcamp.onlineschool.model;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class CourseTest {

    @Test
    void testCourseConstructor() {
        Course course = new Course("CS101", "Java", 3);

        assertEquals("CS101", course.getCourseId());
        assertEquals("Java", course.getName());
        assertEquals(3, course.getCredits());
    }

    @Test
    void testCourseSetters() {
        Course course = new Course("CS101", "Java", 3);

        course.setCourseId("CS102");
        course.setName("Database");
        course.setCredits(4);

        assertEquals("CS102", course.getCourseId());
        assertEquals("Database", course.getName());
        assertEquals(4, course.getCredits());
    }

    @Test
    void testCourseEquality() {
        Course c1 = new Course("CS101", "Java", 3);
        Course c2 = new Course("CS101", "Programming", 4);

        assertEquals(c1, c2);
    }

    @Test
    void testDifferentCourses() {
        Course c1 = new Course("CS101", "Java", 3);
        Course c2 = new Course("CS102", "Java", 3);

        assertNotEquals(c1, c2);
    }

    @Test
    void testHashCode() {
        Course c1 = new Course("CS101", "Java", 3);
        Course c2 = new Course("CS101", "Java", 3);

        assertEquals(c1.hashCode(), c2.hashCode());
    }

    @Test
    void testToString() {
        Course course = new Course("CS101", "Java", 3);

        assertTrue(course.toString().contains("CS101"));
        assertTrue(course.toString().contains("Java"));
        assertTrue(course.toString().contains("credits=3"));
    }

    @Test
    void testEqualityEdgeCases() {
        Course course = new Course("CS101", "Java", 3);

        assertEquals(course, course);
        assertNotEquals(course, null);
        assertNotEquals(course, "CS101");
    }
}
