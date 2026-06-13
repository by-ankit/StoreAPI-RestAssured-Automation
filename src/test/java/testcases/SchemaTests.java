package testcases;

import io.restassured.http.ContentType;
import io.restassured.module.jsv.JsonSchemaValidator;
import org.testng.annotations.Test;
import routes.Routes;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.greaterThan;

public class SchemaTests extends BaseClass {

    @Test
    public void testProductSchema() {
        int productID = configReader.getIntProperty("productId");
        given()
                .pathParam("id", productID)
                .when()
                .get(Routes.GET_PRODUCT_BY_ID)
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("productSchema.json"));
    }

    @Test
    public void testUserSchema() {
        int userID = configReader.getIntProperty("userId");
        given()
                .pathParam("id",userID)
                .when()
                .get(Routes.GET_USER_BY_ID)
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("userSchema.json"));
    }

    @Test
    public void testCartSchema() {
        int cartId = configReader.getIntProperty("cartId");
        given()
                .pathParam("id", cartId)
                .when()
                .get(Routes.GET_CART_BY_ID)
                .then()
                .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("cartSchema.json"));
    }
}