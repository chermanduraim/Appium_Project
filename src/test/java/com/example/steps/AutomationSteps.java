package com.example.steps;

import com.example.api.ApiClient;
import com.example.driver.AppiumDriverManager;
import com.example.screens.SampleAppHomeScreen;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;

import java.util.Map;

public class AutomationSteps {

    private SampleAppHomeScreen homeScreen;
    private final ApiClient apiClient = new ApiClient();
    private Response apiResponse;

    @Given("the user launches the mobile application")
    public void theUserLaunchesTheMobileApplication() {
        homeScreen = new SampleAppHomeScreen(AppiumDriverManager.getDriver());
    }

    @Then("the mobile home screen header should be visible")
    public void theMobileHomeScreenHeaderShouldBeVisible() {
        Assertions.assertTrue(homeScreen.isHomeHeaderVisible(),
                "Expected mobile home screen header to be visible.");
    }

    @When("the client sends a GET request to {string}")
    public void theClientSendsAGetRequestTo(String path) {
        apiResponse = apiClient.sendGet(path);
    }

    @When("the client sends a POST request to {string} with title {string} and body {string} for userId {int}")
    public void theClientSendsAPostRequest(String path, String title, String body, int userId) {
        Map<String, Object> payload = Map.of(
                "title", title,
                "body", body,
                "userId", userId
        );
        apiResponse = apiClient.sendPost(path, payload);
    }

    @Then("the response status code should be {int}")
    public void theResponseStatusCodeShouldBe(int expectedStatusCode) {
        Assertions.assertEquals(expectedStatusCode, apiResponse.getStatusCode());
    }

    @Then("the response JSON field {string} should equal {int}")
    public void theResponseJsonFieldShouldEqual(String jsonPath, int expectedValue) {
        int actualValue = apiResponse.jsonPath().getInt(jsonPath);
        Assertions.assertEquals(expectedValue, actualValue);
    }

    @Then("the response JSON string field {string} should equal {string}")
    public void theResponseJsonStringFieldShouldEqual(String jsonPath, String expectedValue) {
        String actualValue = apiResponse.jsonPath().getString(jsonPath);
        Assertions.assertEquals(expectedValue, actualValue);
    }

    @Then("the response JSON boolean field {string} should be {word}")
    public void theResponseJsonBooleanFieldShouldBe(String jsonPath, String expectedBoolean) {
        boolean actualValue = apiResponse.jsonPath().getBoolean(jsonPath);
        Assertions.assertEquals(Boolean.parseBoolean(expectedBoolean), actualValue);
    }
}
