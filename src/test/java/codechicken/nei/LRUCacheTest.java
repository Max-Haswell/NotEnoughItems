package codechicken.nei;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

@DisplayName("LRU cache")
class LRUCacheTest {

    @Test
    @DisplayName("evicts the least recently used entry once capacity is exceeded")
    void evictsLeastRecentlyUsed() {
        final LRUCache<String, Integer> cache = new LRUCache<>(2);

        cache.put("a", 1);
        cache.put("b", 2);
        cache.put("c", 3);

        assertEquals(2, cache.size());
        assertFalse(cache.containsKey("a"));
        assertTrue(cache.containsKey("b"));
        assertTrue(cache.containsKey("c"));
    }

    @Test
    @DisplayName("accessing an entry makes it the most recently used")
    void accessRefreshesRecency() {
        final LRUCache<String, Integer> cache = new LRUCache<>(2);

        cache.put("a", 1);
        cache.put("b", 2);
        cache.get("a");
        cache.put("c", 3);

        assertTrue(cache.containsKey("a"));
        assertFalse(cache.containsKey("b"));
        assertTrue(cache.containsKey("c"));
    }

    @Test
    @DisplayName("updating an existing key does not grow the cache")
    void updateDoesNotGrow() {
        final LRUCache<String, Integer> cache = new LRUCache<>(2);

        cache.put("a", 1);
        cache.put("a", 2);

        assertEquals(1, cache.size());
        assertEquals(2, cache.get("a"));
    }

}
