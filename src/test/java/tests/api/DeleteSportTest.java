package tests.api;

import base.BaseTest;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeleteSportTest extends BaseTest {

    @Test
    public void testDeleteSport() {
        int sportId = 1; // ganti dengan ID yang valid

        given()
                .when()
                .delete("/sport-categories/" + sportId)
                .then()
                .statusCode(204);
    }
}
