package com.example.api;

import com.example.config.ConfigReader;
import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

import java.util.Map;

public class ApiClient {

    public Response sendGet(String path) {
        String baseUrl = ConfigReader.get("api.base.url");
        return RestAssured
                .given()
                .baseUri(baseUrl)
                .accept(ContentType.JSON)
                .when()
                .get(path)
                .then()
                .extract()
                .response();
    }

    public Response sendPost(String path, Map<String, Object> payload) {
        String baseUrl = ConfigReader.get("api.base.url");
        return RestAssured
                .given()
                .baseUri(baseUrl)
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
                .when()
                .post(path)
                .then()
                .extract()
                .response();
    }
}
