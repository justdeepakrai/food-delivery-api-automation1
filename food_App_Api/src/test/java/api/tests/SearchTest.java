package api.tests;

import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;

public class SearchTest extends BaseTest {

    @Test
    public void searchOrdersByKeywordTest() {
        logRequest("/posts?title=order", null);

        Response response = given()
                .get("/posts?title=order");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Order search failed!");
    }

    @Test
    public void searchMenuByKeywordTest() {
        logRequest("/comments?postId=1", null);

        Response response = given()
                .get("/comments?postId=1");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Menu search failed!");
    }

    @Test
    public void searchRestaurantByUsernameTest() {
        logRequest("/users?username=Bret", null);

        Response response = given()
                .get("/users?username=Bret");

        logResponse(response);

        Assert.assertEquals(response.getStatusCode(), 200, "Restaurant search failed!");
    }
}
