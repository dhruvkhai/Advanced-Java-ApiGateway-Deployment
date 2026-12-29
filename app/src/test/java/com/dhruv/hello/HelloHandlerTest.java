package com.dhruv.hello;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

public class HelloHandlerTest {

    @Test
    void returnVersion() {
        var response = new HelloHandler().handleRequest(null, null);
        assertEquals(200, response.getStatusCode());
        assertTrue(response.getBody().contains("1.0.0"));
    }
}
