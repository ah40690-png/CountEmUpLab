package org.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AppTest {

    @Test
    void testInitialValue() {
        Counter counter = new Counter();
        assertEquals("$0.00", counter.total());
        assertEquals(0, counter.overflows());
    }

    @Test
    void testAddValues() {
        Counter counter = new Counter();
        counter.tens();
        counter.tens();
        counter.hundreths();
        assertEquals("$20.01", counter.total());
    }

    @Test
    void testOverflowWraps() {
        Counter counter = new Counter();
        for (int i = 0; i < 10000; i++) {
            counter.hundreths();
        }
        assertEquals("$0.00", counter.total());
        assertEquals(1, counter.overflows());
    }

    @Test
    void testClearResets() {
        Counter counter = new Counter();
        counter.tens();
        counter.clear();
        assertEquals("$0.00", counter.total());
        assertEquals(0, counter.overflows());
    }
}
