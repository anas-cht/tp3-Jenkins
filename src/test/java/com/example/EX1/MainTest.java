package com.example.EX1.test;

import org.junit.jupiter.api.Test;
import java.io.*;

import static org.junit.jupiter.api.Assertions.*;

class MainTest {

    @Test
    void testMainMadToEur() {
        String input = "100\n1\n";
        InputStream in = new ByteArrayInputStream(input.getBytes());
        System.setIn(in);

        assertDoesNotThrow(() -> Main.main(new String[]{}));
    }
}
