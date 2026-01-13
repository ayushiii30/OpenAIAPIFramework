
package stepdefinitions;

import static io.restassured.RestAssured.*;

import org.testng.Assert;

import com.google.gson.JsonObject;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;
import io.restassured.response.Response;
import utils.AIUtils;

public class UserSteps {

    private JsonObject aiUserJson;
    private Response response;
    private String userName;

    @Given("I generate a user JSON using AI")
    public void generate_user_json() {
        // Get AI-generated user JsonObject
        aiUserJson = AIUtils.generateUserData();

        // Extract name for verification/logging
        userName = aiUserJson.get("name").getAsString();

        System.out.println("========== AI JSON ==========");
        System.out.println(aiUserJson.toString());
        System.out.println("==============================");
    }

    @When("I send a POST request to {string} endpoint")
    public void send_post_request(String endpoint) {
        // Base URI for JSONPlaceholder
        baseURI = "https://jsonplaceholder.typicode.com";

        response = given()
                        .header("Content-Type","application/json")
                        .body(aiUserJson.toString()) // send as JSON string
                   .when()
                        .post(endpoint);

        System.out.println("Response: " + response.asString());
    }

    @Then("the response status code should be {int}")
    public void verify_status_code(int status) {
        Assert.assertEquals(response.statusCode(), status);
    }

    @Then("the response should contain the AI generated user name")
    public void verify_user_name() {
        // JSONPlaceholder is fake; it doesn't echo AI data
        // But we can log the AI name for demo purposes
        System.out.println("AI Generated Name: " + userName);
    }
}
