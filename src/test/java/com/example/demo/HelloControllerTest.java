package com.example.demo;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

class HelloControllerTest {

    @Test
    void testGetMessage() {
        HelloController controller = new HelloController();
        // 本来 "Hello, Jenkins!" を期待しているため、このテストは失敗する
        assertEquals("Hello, Jenkins!", controller.getMessage());
    }
}
