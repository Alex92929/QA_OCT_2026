package org.prog;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class RandomUserTest {

    @Test
    public void testRandomUserApi() {
        RestAssured.baseURI = "https://randomuser.me";

        Response response = given()
                .queryParam("inc", "location,login")
                .when()
                .get("/api/")
                .then()
                .statusCode(200)
                .extract().response();

        String streetName = response.jsonPath().getString("results[0].location.street.name");
        Integer streetNumber = response.jsonPath().getInt("results[0].location.street.number");
        String sha256 = response.jsonPath().getString("results[0].login.sha256");

        System.out.println("Street name: " + streetName);
        System.out.println("Street number: " + streetNumber);
        System.out.println("SHA256: " + sha256);

        Assert.assertNotNull(streetName, "Street name не должен быть null");
        Assert.assertFalse(streetName.trim().isEmpty(), "Street name не должен быть пустым");

        Assert.assertNotNull(streetNumber, "Street number не должен быть null");
        Assert.assertTrue(streetNumber > 0, "Street number должен быть больше 0");

        Assert.assertNotNull(sha256, "SHA256 не должен быть null");
        Assert.assertEquals(sha256.length(), 64, "Длина SHA256 должна быть 64 символа");
    }
}