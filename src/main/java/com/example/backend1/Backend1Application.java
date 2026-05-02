package com.example.backend1;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/*
 * Instructions:
 *
 * How to run the backend:
 * 1. Ensure MySQL is running and the database 'auth_db' exists.
 * 2. Update src/main/resources/application.properties with your MySQL credentials if different.
 * 3. Open terminal in backend1 folder and run: mvn spring-boot:run
 * 4. The backend will start on http://localhost:8080
 *
 * How to import into Spring Tool Suite (STS):
 * 1. Open STS.
 * 2. Go to File > Import > Maven > Existing Maven Projects.
 * 3. Browse to the backend1 folder and select it.
 * 4. Click Finish. STS will import the project and download dependencies.
 */

@SpringBootApplication
public class Backend1Application {

    public static void main(String[] args) {
        SpringApplication.run(Backend1Application.class, args);
    }

}