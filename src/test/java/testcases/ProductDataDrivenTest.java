package testcases;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import pojo.Product;
import routes.Routes;

import java.util.Map;

import static io.restassured.RestAssured.given;

import static org.hamcrest.Matchers.*;

public class ProductDataDrivenTest extends BaseClass {

    @Test(dataProvider = "jsonDataProvider", dataProviderClass = utils.DataProviders.class)
    public void testAddNewProductWithJson(Map<String, String> data) {
        String title = data.get("title");
        double price = Double.parseDouble(data.get("price"));
        String description = data.get("description");
        String image = data.get("image");
        String category = data.get("category");

        Product newProduct = new Product(title, price, description, image, category);

        int productID = given()
                .contentType(ContentType.JSON)
                .body(newProduct)
                .when()
                .post(Routes.CREATE_PRODUCT)
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("title", equalTo(newProduct.getTitle()))
                .extract().jsonPath().getInt("id");
        //System.out.println("Product ID : " + productID);

        //deleting the product
        given()
                .pathParam("id",productID)
                .when()
                .delete(Routes.DELETE_PRODUCT)
                .then()
                .statusCode(200);
        //System.out.println("Delete Product ID : " + productID);

    }
}