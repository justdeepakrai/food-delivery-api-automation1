package api.tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class UserTest extends BaseTest {

    @Test
    public void createUserTest() {
        String payload = "{\n" +
                "  \"name\": \"Deepak Rai\",\n" +
                "  \"username\": \"deepak\",\n" +
                "  \"email\": \"deepak@example.com\"\n" +
                "}";

        logRequest("/users", payload);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(payload)
                .post("/users");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 201, "User creation failed!");
    }

    @Test
    public void updateUserTest() {
        String payload = "{\n" +
                "  \"id\": 1,\n" +
                "  \"name\": \"Deepak Updated\",\n" +
                "  \"username\": \"deepakrai\",\n" +
                "  \"email\": \"deepakrai@example.com\"\n" +
                "}";

        logRequest("/users/1", payload);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(payload)
                .put("/users/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "User update failed!");
    }

    @Test
    public void deleteUserTest() {
        logRequest("/users/1", "{}");

        Response response = given()
                .delete("/users/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "User deletion failed!");
    }

    @Test
    public void getUserByIdTest() {
        logRequest("/users/1", null);

        Response response = given()
                .get("/users/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Get user by ID failed!");
    }
}
