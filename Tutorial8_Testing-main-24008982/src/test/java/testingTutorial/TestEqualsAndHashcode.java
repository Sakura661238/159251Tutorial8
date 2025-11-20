package testingTutorial;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assumptions.*;

/**
 * Test class for verifying equals and hashCode contract
 * 1. Lecturer class breaks the contract (test fails)
 * 2. Student class follows the contract (test passes)
 */
public class TestEqualsAndHashcode {

    // Test Lecturer: equals and hashCode contract is broken
    @Test
    void testLecturerEqualsAndHashCodeContract() {
        // Create two Lecturer objects: equal (same id and firstName), different name
        Lecturer lecturer1 = new Lecturer(1, "Alice", "Smith");
        Lecturer lecturer2 = new Lecturer(1, "Alice", "Jones");

        // Assume the two objects are equal (A in implication A→B)
        assumeTrue(lecturer1.equals(lecturer2), "Lecturer objects should be equal");

        // Assert their hashCodes are the same (B in implication A→B)
        // This test will FAIL because hashCode includes 'name' while equals ignores it
        assertEquals(lecturer1.hashCode(), lecturer2.hashCode(),
                "Equal Lecturer objects must have the same hashCode");
    }

    // Test Student: equals and hashCode contract is followed
    @Test
    void testStudentEqualsAndHashCodeContract() {
        // Create two identical Student objects
        Student student1 = new Student(2, "Bob", "Brown");
        Student student2 = new Student(2, "Bob", "Brown");

        // Assume the two objects are equal
        assumeTrue(student1.equals(student2), "Student objects should be equal");

        // Assert their hashCodes are the same (test passes)
        assertEquals(student1.hashCode(), student2.hashCode(),
                "Equal Student objects must have the same hashCode");
    }
}