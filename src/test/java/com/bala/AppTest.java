package com.bala;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class AppTest {

    private final App app = new App();

    @Test
    void greetingUsesProvidedName() {
        assertEquals(
                "Hello, Bala! Welcome to the CodeAlpha Java Gradle project.",
                app.greeting("Bala"));
    }

    @Test
    void greetingHandlesBlankName() {
        assertEquals("Hello, DevOps learner!", app.greeting(" "));
    }

    @Test
    void addReturnsSum() {
        assertEquals(42, app.add(20, 22));
    }
}
