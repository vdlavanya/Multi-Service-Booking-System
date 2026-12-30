
package com.booking.test;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;

public class RegistrationTest {

    public static void main(String[] args) throws Exception {

        String json = """
                {
                    "username": "lavanya",
                    "password": "Test@123"
                }
                """;

        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://localhost:8080/login"))
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(json))
                .build();

        HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
        );

        System.out.println("Status Code: " + response.statusCode());
        System.out.println("Response: " + response.body());
    }
}




//1. RegistrationTest sent a POST request to /register.
//2. UserController received the registration details.
//3. UserService checked whether the username already existed.
//4. BCrypt hashed the password.
//5. UserRepository saved the user in MySQL.
//6. Spring Boot returned the registered user's details.
