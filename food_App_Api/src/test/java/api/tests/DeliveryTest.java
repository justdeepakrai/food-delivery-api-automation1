package api.tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class DeliveryTest extends BaseTest {

    @Test
    public void createDeliveryRequestTest() {
        String payload = "{\n" +
                "  \"userId\": 1,\n" +
                "  \"title\": \"Delivery Requested\",\n" +
                "  \"body\": \"Order #101 delivery requested at 123 Main Street\"\n" +
                "}";

        logRequest("/posts", payload);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(payload)
                .post("/posts");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 201, "Delivery request creation failed!");
    }

    @Test
    public void updateDeliveryStatusTest() {
        String payload = "{\n" +
                "  \"id\": 1,\n" +
                "  \"userId\": 1,\n" +
                "  \"title\": \"Out for Delivery\",\n" +
                "  \"body\": \"Order #101 is out for delivery\"\n" +
                "}";

        logRequest("/posts/1", payload);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(payload)
                .put("/posts/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Delivery status update failed!");
    }

    @Test
    public void trackDeliveryTest() {
        logRequest("/posts/1", null);

        Response response = given()
                .get("/posts/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Delivery tracking failed!");
    }

    @Test
    public void cancelDeliveryTest() {
        logRequest("/posts/1", "{}");

        Response response = given()
                .delete("/posts/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Delivery cancel failed!");
    }
}
