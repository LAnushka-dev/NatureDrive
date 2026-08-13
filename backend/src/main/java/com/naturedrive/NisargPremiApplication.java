package com.naturedrive;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// @SpringBootApplication = combines 3 annotations:
// @Configuration (this class can define beans)
// @EnableAutoConfiguration (Spring guesses your setup - e.g. sees h2 on classpath, wires a DB)
// @ComponentScan (Spring scans this package + sub-packages for @RestController, @Service, etc)
@SpringBootApplication
public class NisargPremiApplication {

    public static void main(String[] args) {
        // This one line starts an embedded web server (Tomcat) on port 8080
        // and boots up the whole application context.
        SpringApplication.run(NisargPremiApplication.class, args);
    }
}
