package api.tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class PaymentTest extends BaseTest {

    @Test
    public void initiatePaymentTest() {
        String payload = "{\n" +
                "  \"userId\": 1,\n" +
                "  \"title\": \"Payment Initiated\",\n" +
                "  \"body\": \"Payment of 500 INR initiated for Order #101\"\n" +
                "}";

        logRequest("/posts", payload);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(payload)
                .post("/posts");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 201, "Payment initiation failed!");
    }

    @Test
    public void verifyPaymentTest() {
        String payload = "{\n" +
                "  \"id\": 1,\n" +
                "  \"userId\": 1,\n" +
                "  \"title\": \"Payment Verified\",\n" +
                "  \"body\": \"Payment of 500 INR verified for Order #101\"\n" +
                "}";

        logRequest("/posts/1", payload);

        Response response = given()
                .header("Content-Type", "application/json")
                .body(payload)
                .put("/posts/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Payment verification failed!");
    }

    @Test
    public void getPaymentStatusTest() {
        logRequest("/posts/1", null);

        Response response = given()
                .get("/posts/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Get payment status failed!");
    }

    @Test
    public void cancelPaymentTest() {
        logRequest("/posts/1", "{}");

        Response response = given()
                .delete("/posts/1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Payment cancel failed!");
    }
}
