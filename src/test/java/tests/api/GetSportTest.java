package tests.api;

import base.BaseTest;
import io.restassured.response.Response;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;

public class GetSportTest extends BaseTest {

    @Test
    public void testGetAllSports() {
        given()
                .log().all()
                .when()
                .get("/sport-categories") // sesuaikan endpoint
                .then()
                .log().all()
                .statusCode(200)
                .body("size()", greaterThan(0)); // pastikan response tidak kosong
    }
}
