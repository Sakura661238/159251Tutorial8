package testingTutorial;

import org.junit.jupiter.api.*;
import static org.junit.jupiter.api.Assertions.*;

import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.Map;

/**
 * Test class for comparing IdentityHashMap and HashMap behaviors
 * 1. IdentityHashMap test fails (violates Map contract)
 * 2. HashMap test passes (follows Map contract)
 */
public class TestMaps {

    // Test IdentityHashMap: fails because it uses reference equality
    @Test
    void testIdentityHashMapBehavior() {
        // Create two equal but non-identical keys
        Lecturer key1 = new Lecturer(1, "Alice", "Smith");
        Lecturer key2 = new Lecturer(1, "Alice", "Smith");

        Map<Lecturer, String> identityMap = new IdentityHashMap<>();
        identityMap.put(key1, "Math Lecturer");

        // This test FAILS: IdentityHashMap requires reference equality (key1 == key2)
        assertEquals("Math Lecturer", identityMap.get(key2),
                "IdentityHashMap should retrieve value with equal key");
    }

    // Test HashMap: passes because it uses object equality
    @Test
    void testHashMapBehavior() {
        // Create two equal but non-identical keys
        Lecturer key1 = new Lecturer(1, "Alice", "Smith");
        Lecturer key2 = new Lecturer(1, "Alice", "Smith");

        Map<Lecturer, String> hashMap = new HashMap<>();
        hashMap.put(key1, "Math Lecturer");

        // This test PASSES: HashMap uses equals() for key comparison
        assertEquals("Math Lecturer", hashMap.get(key2),
                "HashMap should retrieve value with equal key");
    }
}