package tests.api;

import base.BaseTest;
import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class UpdateSportTest extends BaseTest {

    @Test
    public void testUpdateSport() {
        int sportId = 1; // ganti dengan ID yang valid

        JSONObject requestBody = new JSONObject();
        requestBody.put("name", "Updated Sport");
        requestBody.put("description", "Updated Description");

        given()
                .contentType(ContentType.JSON)
                .body(requestBody.toString())
                .when()
                .put("/sport-categories/" + sportId)
                .then()
                .log().all()
                .statusCode(200)
                .body("name", equalTo("Updated Sport"))
                .body("description", equalTo("Updated Description"));
    }
}
