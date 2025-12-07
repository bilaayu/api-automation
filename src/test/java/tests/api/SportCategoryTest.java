package tests.api;

import base.BaseTest;
import io.restassured.http.ContentType;
import org.json.JSONObject;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class SportCategoryTest extends BaseTest {

    private static int sportId; // Akan menyimpan ID sport category yang dibuat

    @Test(priority = 1)
    public void createSportCategory() {
        JSONObject createBody = new JSONObject();
        createBody.put("name", "Basketball");
        createBody.put("description", "Indoor sport");

        sportId = given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(createBody.toString())
                .when()
                .post("/sport-categories")
                .then()
                .log().all()
                .statusCode(201)
                .body("name", equalTo("Basketball"))
                .extract()
                .path("id");
    }

    @Test(priority = 2, dependsOnMethods = "createSportCategory")
    public void getSportCategory() {
        given()
                .log().all()
                .when()
                .get("/sport-categories/" + sportId)
                .then()
                .log().all()
                .statusCode(200)
                .body("name", equalTo("Basketball"));
    }

    @Test(priority = 3, dependsOnMethods = "getSportCategory")
    public void updateSportCategory() {
        JSONObject updateBody = new JSONObject();
        updateBody.put("name", "Basketball Updated");
        updateBody.put("description", "Indoor sport updated");

        given()
                .log().all()
                .contentType(ContentType.JSON)
                .body(updateBody.toString())
                .when()
                .put("/sport-categories/" + sportId)
                .then()
                .log().all()
                .statusCode(200)
                .body("name", equalTo("Basketball Updated"));
    }

    @Test(priority = 4, dependsOnMethods = "updateSportCategory")
    public void deleteSportCategory() {
        given()
                .log().all()
                .when()
                .delete("/sport-categories/" + sportId)
                .then()
                .log().all()
                .statusCode(204);
    }
}
