package api.tests;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.annotations.BeforeClass;

public class BaseTest {

    @BeforeClass
    public void setup() {
        RestAssured.baseURI = "https://jsonplaceholder.typicode.com";
    }

    protected void logRequest(String endpoint, String payload) {
        System.out.println("=== REQUEST ===");
        System.out.println("Endpoint: " + endpoint);
        if (payload != null) {
            System.out.println("Payload: " + payload);
        }
        System.out.println("================");
    }

    protected void logResponse(Response response) {
        System.out.println("=== RESPONSE ===");
        System.out.println("Status Code: " + response.getStatusCode());
        System.out.println("Body: " + response.getBody().asPrettyString());
        System.out.println("================");
    }
}
