package api.tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class RestaurantTest extends BaseTest {

    @Test
    public void createRestaurantTest() {
        String payload = "{\n" +
                "  \"name\": \"Dominos Pizza\",\n" +
                "  \"username\": \"dominos\",\n" +
                "  \"email\": \"dominos@pizza.com\"\n" +
                "}";

        logRequest("/users", payload);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(payload)
                .post("/users");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 201, "Restaurant creation failed!");
    }

    @Test
    public void updateRestaurantTest() {
        String payload = "{\n" +
                "  \"id\": 1,\n" +
                "  \"name\": \"Pizza Hut\",\n" +
                "  \"username\": \"pizzahut\",\n" +
                "  \"email\": \"info@pizzahut.com\"\n" +
                "}";

        logRequest("/users/1", payload);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(payload)
                .put("/users/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Restaurant update failed!");
    }

    @Test
    public void deleteRestaurantTest() {
        logRequest("/users/1", "{}");

        Response response = given()
                .delete("/users/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Restaurant deletion failed!");
    }

    @Test
    public void getRestaurantByIdTest() {
        logRequest("/users/1", null);

        Response response = given()
                .get("/users/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Get restaurant by ID failed!");
    }
}
