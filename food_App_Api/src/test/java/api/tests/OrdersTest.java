package api.tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class OrdersTest extends BaseTest {

    @Test
    public void createOrderTest() {
        String payload = "{\n" +
                "  \"userId\": 1,\n" +
                "  \"title\": \"Order Pizza\",\n" +
                "  \"body\": \"Large cheese pizza with extra toppings\"\n" +
                "}";

        logRequest("/posts", payload);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(payload)
                .post("/posts");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 201, "Order creation failed!");
    }

    @Test
    public void updateOrderTest() {
        String payload = "{\n" +
                "  \"id\": 1,\n" +
                "  \"userId\": 1,\n" +
                "  \"title\": \"Order Burger\",\n" +
                "  \"body\": \"Veggie burger with fries\"\n" +
                "}";

        logRequest("/posts/1", payload);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(payload)
                .put("/posts/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Order update failed!");
    }

    @Test
    public void cancelOrderTest() {
        logRequest("/posts/1", "{}");

        Response response = given()
                .header("Content-Type", "application/json")
                .delete("/posts/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Order cancel failed!");
    }

    @Test
    public void getOrderByIdTest() {
        logRequest("/posts/1", null);

        Response response = given()
                .get("/posts/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Get order by ID failed!");
    }
}
