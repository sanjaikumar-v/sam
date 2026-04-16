package com.dev.app;
import org.junit.Test;
import static org.junit.Assert.*;

public class AppTest {
    @Test
    public void testApp() {
        assertEquals(15, App.add(10, 5));
        assertFalse(App.isEven(7));
    }
}