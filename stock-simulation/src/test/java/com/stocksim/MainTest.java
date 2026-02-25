package com.stocksim;

import org.junit.jupiter.api.Test;

import java.lang.reflect.Method;
import java.lang.reflect.Modifier;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void mainClassLoads() {
        assertDoesNotThrow(() -> Class.forName("com.stocksim.Main"));
    }

    @Test
    void mainEntryPointRuns() {
        assertDoesNotThrow(() -> {
            Class<?> mainClass = Class.forName("com.stocksim.Main");
            Method mainMethod = mainClass.getMethod("main", String[].class);

            assertTrue(Modifier.isPublic(mainMethod.getModifiers()));
            assertTrue(Modifier.isStatic(mainMethod.getModifiers()));
            assertEquals(void.class, mainMethod.getReturnType());

            mainMethod.invoke(null, (Object) new String[]{});
        });
    }
}
