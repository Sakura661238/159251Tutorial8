package testingTutorial;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Test class for Collections.unmodifiableList
 * 1. Verify add() throws UnsupportedOperationException
 * 2. Verify unmodifiable list is iterable
 */
public class TestUnmodfiableLists {

    // Test add() method throws exception for unmodifiable list
    @Test
    void testUnmodifiableListAddThrowsException() {
        List<String> originalList = new ArrayList<>();
        originalList.add("Java");
        List<String> unmodifiableList = Collections.unmodifiableList(originalList);

        // Assert that add() throws UnsupportedOperationException
        assertThrows(UnsupportedOperationException.class, () -> {
            unmodifiableList.add("JUnit");
        }, "Unmodifiable list should throw exception on add()");
    }

    // Test unmodifiable list is iterable
    @Test
    void testUnmodifiableListIsIterable() {
        List<Integer> originalList = new ArrayList<>();
        originalList.add(1);
        originalList.add(2);
        List<Integer> unmodifiableList = Collections.unmodifiableList(originalList);

        // Verify the list is an instance of Iterable (supports iteration)
        assertTrue(unmodifiableList instanceof Iterable,
                "Unmodifiable list should be Iterable");

        // Optional: Verify iteration works (no exception thrown)
        assertDoesNotThrow(() -> {
            for (Integer num : unmodifiableList) {
                // Iteration logic (no-op, just verify no exception)
            }
        }, "Iteration over unmodifiable list should not throw exception");
    }
}
