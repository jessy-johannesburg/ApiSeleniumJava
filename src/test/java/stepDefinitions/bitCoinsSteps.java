package stepDefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Assert;

public class bitCoinsSteps {

    Response response;
    String gbpRate;

    @Given("I call the Bitcoin API")
    public void call_api() {
        response = RestAssured
                .given()
                .baseUri("https://api.coindesk.com/v1/bpi/currentprice.json")
                .when()
                .get();
    }

    @When("I extract GBP rate")
    public void extract_gbp_rate() {

        gbpRate = response.jsonPath().getString("bpi.GBP.rate");
    }

    @Then("I should print the GBP rate")
    public void print_rate() {
        System.out.println("GBP Rate: " + gbpRate);
        Assert.assertFalse(gbpRate.isEmpty());
    }
}
