package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.testng.Assert;

public class placeholderSteps {

    Response response;

    @Given("I hit the posts API")
    public void hit_posts_api() {
        response = RestAssured.given()
                .baseUri("https://jsonplaceholder.typicode.com/posts/1")
                .when()
                .get();
    }

    @Then("I should get status code {int}")
    public void verify_status_code(int statusCode) {
        Assert.assertEquals(response.getStatusCode(), statusCode);
//        System.out.println("Code ="+ statusCode);
    }

    @Then("I should verify post id is {int}")
    public void verify_post_id(int expectedId) {
        int actualId = response.jsonPath().getInt("id");
        Assert.assertEquals(actualId, expectedId);
//        System.out.println("Post ID = " + actualId);
    }

    @Then("I should verify post title is {string}")
    public void iShouldVerifyPostTitleIs(String expectedTitle) {
        String actualTitle =  response.jsonPath().getString("title");
        Assert.assertEquals(actualTitle,expectedTitle);
//        System.out.println("Title = "+ actualTitle );

    }
}