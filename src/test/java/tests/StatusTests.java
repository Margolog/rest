package tests;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.containsString;
import static io.restassured.RestAssured.given;
import static io.restassured.module.jsv.JsonSchemaValidator.matchesJsonSchemaInClasspath;
import static org.hamcrest.Matchers.is;

public class StatusTests extends TestBase {

    @Test
    @DisplayName("Тест с занятия")
    public void statusTest() {
        given()
                .log().all()
                .auth().basic("user1", "1234")
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(200);
    }

    @Test
    @DisplayName("Тест с занятия")
    public void unauthorizedStatusTest() {
        given()
                .log().all()
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(401);
    }

    @Test
    @DisplayName("Проверка текста \"Selenoid 1.11.3 built at...\"")
    void validationMessageTest() {
        given()
                .log().all()
                .auth().basic("user1", "1234")
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(200)
                .body("value.message", containsString("Selenoid 1.11.3 built"));
    }

    @Test
    @DisplayName("Проверка ready: true")
    void validationValueTrueTest() {
        given()
                .log().all()
                .auth().basic("user1", "1234")
                .log().headers()
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(200)
                .body("value.ready", is(true));
    }

    @Test
    @DisplayName("Проверка  json-schema")
    void validationJsonSchemaTest() {
        given()
                .log().all()
                .auth().basic("user1", "1234")
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(200)
                .body(matchesJsonSchemaInClasspath("schemas/status_response_schema.json"));
    }

    @Test
    @DisplayName("Негативный кейс - авторизация без логина")
    void authorizationWithoutLoginTest() {
        given()
                .log().all()
                .auth().basic("", "1234")
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(401)
                .body(containsString("Authorization Required"));
    }

    @Test
    @DisplayName("Негативный кейс - авторизация без пароля")
    void authorizationWithoutPasswordTest() {
        given()
                .log().all()
                .auth().basic("user1", "")
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(401)
                .body(containsString("Authorization Required"));
    }

    @Test
    @DisplayName("Негативный кейс - авторизация с неправильным паролем")
    void authorizationWithWrongPasswordTest() {
        given()
                .log().all()
                .auth().basic("user1", "12345")
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(401).
                body(containsString("Authorization Required"));
    }

    @Test
    @DisplayName("Негативный кейс - авторизация с неправильным логином")
    void authorizationWithWrongLoginTest() {
        given()
                .log().all()
                .auth().basic("papappa", "1234")
                .when()
                .get("/status")
                .then()
                .log().all()
                .statusCode(401)
                .body(containsString("Authorization Required"));
    }
}