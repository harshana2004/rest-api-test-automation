package apitest;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class CategoryDetailsTests {

    @Test
    public void validateCategoryDetails() {

        //API endpoint for category details
        String endPointUrl = "https://api.tmsandbox.co.nz/v1/Categories/6327/Details.json?catalogue=false";

        //call the API
        Response response = RestAssured
                .given()
                .when()
                .get(endPointUrl)
                .then()
                .statusCode(200)
                .extract()
                .response();


        //Validate acceptance criteria 1 - Name
        String categoryName = response.path("Name");
        Assertions.assertEquals("Carbon credits", categoryName, "Category name should equal to 'Carbon credits'");

        //Validate acceptance criteria 2 - CanRelist
        Boolean canRelist = response.path("CanRelist");
        Assertions.assertTrue(canRelist, "Category should allow relisting");

        //Validate acceptance criteria 3 - Gallery description text
        String galleryDescriptionText = response.path(
                "Promotions.find { it.Name =='Gallery'}.Description");
        Assertions.assertTrue(galleryDescriptionText.contains("Good position in category"),
                "Gallery promotion description includes the required text");
    }
}
