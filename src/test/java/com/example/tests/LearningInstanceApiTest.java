package com.example.tests;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class LearningInstanceApiTest {

    private final String BASE = "https://reqres.in";
    private String token;

    @BeforeClass
    public void login() {
        // login using valid credentials
        Response loginResp = RestAssured.given()
                .baseUri(BASE)
                .header("x-api-key", "YOUR_API_KEY_HERE")   // replace YOUR_API_KEY_HERE with actual API_KEY 
                .contentType(ContentType.JSON)
                .body("{ \"email\": \"eve.holt@reqres.in\", \"password\": \"cityslicka\" }")
                .post("/api/login");

        System.out.println("Please Give a valid API key then only this test case will return 200");

        System.out.println("Login Response: " + loginResp.getBody().asString());

        // Validate login success
        assertThat("Login failed", loginResp.getStatusCode(), is(200));
        token = loginResp.jsonPath().getString("token");
        assertThat(token, notNullValue());
    }

    @Test
    public void createLearningInstanceAndValidate() {
       
        String payload = "{ \"name\": \"test-learning-instance\", \"job\": \"demo\" }";

        Response createResp = RestAssured.given()
                .baseUri(BASE)
                .contentType(ContentType.JSON)
                .header("Authorization", "Bearer " + token)
                .body(payload)
                .post("/api/users");

        System.out.println("Create Response: " + createResp.getBody().asString());

        // Validations
        assertThat(createResp.getStatusCode(), is(201));
        assertThat(createResp.jsonPath().getString("name"), equalTo("test-learning-instance"));
        assertThat(createResp.jsonPath().getString("id"), notNullValue());
        assertThat(createResp.time(), lessThan(5000L));
    }
}
