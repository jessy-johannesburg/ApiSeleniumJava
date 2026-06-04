import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.Assert;
import org.junit.Test;

public class bitCoinTest {

    @Test
    public void verifyJsonPlaceholderId() {

        Response response = RestAssured
                .given()
                .baseUri("https://jsonplaceholder.typicode.com/posts/1")
                .when()
                .get();

        String actualId = response.jsonPath().getString("id");

        System.out.println("ID : " + actualId);

        Assert.assertNotNull(actualId);
        Assert.assertFalse(actualId.isEmpty());
    }
}