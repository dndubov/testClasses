package com.gridnine.testing;

import org.junit.jupiter.api.Test;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainOutput() {
        ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
        PrintStream originalOut = System.out;
        System.setOut(new PrintStream(outputStream));

        try {
            Main.main(new String[]{});

            String output = outputStream.toString();
            assertTrue(output.contains("ИСХОДНЫЙ НАБОР ПЕРЕЛЁТОВ"));
            assertTrue(output.contains("ФИЛЬТР 1"));
            assertTrue(output.contains("ФИЛЬТР 2"));
            assertTrue(output.contains("ФИЛЬТР 3"));

        } finally {
            System.setOut(originalOut);
        }
    }
}