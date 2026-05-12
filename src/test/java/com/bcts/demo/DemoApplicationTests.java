package com.bcts.demo;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest(properties = {
    "spring.datasource.url=jdbc:sqlite:library.db",
    "spring.datasource.driver-class-name=org.sqlite.JDBC",
    "spring.datasource.username=sa",
    "spring.datasource.password=sa"
})
class DemoApplicationTests {

    @Test
    void contextLoads() {
        // App context will initialize successfully bypassing the properties file
    }
}
