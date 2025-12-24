package Utils;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.Map;

public class ApiClient {

    // ---------- WITHOUT HEADERS ----------

    public static Response get(String endpoint) {
        return baseRequest()
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }

    public static Response post(String endpoint, String body) {
        return baseRequest()
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
    }

    public static Response put(String endpoint, String body) {
        return baseRequest()
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .extract()
                .response();
    }

    public static Response delete(String endpoint, String body) {
        return baseRequest()
                .body(body)
                .when()
                .delete(endpoint)
                .then()
                .extract()
                .response();
    }

    // ---------- WITH HEADERS ----------

    public static Response get(String endpoint, Map<String, String> headers) {
        return baseRequest()
                .headers(headers)
                .when()
                .get(endpoint)
                .then()
                .extract()
                .response();
    }

    public static Response post(String endpoint, String body, Map<String, String> headers) {
        return baseRequest()
                .headers(headers)
                .body(body)
                .when()
                .post(endpoint)
                .then()
                .extract()
                .response();
    }

    public static Response put(String endpoint, String body, Map<String, String> headers) {
        return baseRequest()
                .headers(headers)
                .body(body)
                .when()
                .put(endpoint)
                .then()
                .extract()
                .response();
    }

    public static Response delete(String endpoint, String body, Map<String, String> headers) {
        return baseRequest()
                .headers(headers)
                .body(body)
                .when()
                .delete(endpoint)
                .then()
                .extract()
                .response();
    }

    // ---------- COMMON BASE REQUEST ----------

    private static RequestSpecification baseRequest() {
        return RestAssured
                .given()
                .contentType(ContentType.JSON);
    }
}

