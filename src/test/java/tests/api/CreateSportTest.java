package tests.api;

import base.BaseTest;
import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class CreateSportTest extends BaseTest {

    @Test
    public void testCreateSport() {
        JSONObject requestBody = new JSONObject();
        requestBody.put("name", "Football"); // ganti sesuai data valid
        requestBody.put("description", "Popular sport");

        given()
                .contentType(ContentType.JSON)
                .body(requestBody.toString())
                .when()
                .post("/sport-categories") // sesuaikan endpoint
                .then()
                .log().all()
                .statusCode(201)
                .body("name", equalTo("Football"))
                .body("description", equalTo("Popular sport"));
    }
}
