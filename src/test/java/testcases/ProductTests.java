package testcases;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import payloads.Payload;
import pojo.Product;
import routes.Routes;

import java.util.List;

import static io.restassured.RestAssured.given;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;


public class ProductTests extends BaseClass {

    /**
     * 1. Getting all the products
     */
    @Test
    public void testGetAllProducts() {

        given()
                .when()
                .get(Routes.GET_ALL_PRODUCTS)
                .then()
                .statusCode(200);
    }

    /**
     * 2. Retrieve a single product by id
     */
    @Test
    public void testGetSingleProductById() {
        int productID = configReader.getIntProperty("productId");
        given()
                .pathParam("id", productID)
                .when()
                .get(Routes.GET_PRODUCT_BY_ID)
                .then()
                .statusCode(200);
    }

    /**
     * 3. Retrieve a limited number of product
     */
    @Test
    public void testGetLimitedProducts() {
        int desireLimit = configReader.getIntProperty("limit");
        given()
                .pathParam("limit", desireLimit)
                .when()
                .get(Routes.GET_PRODUCT_BY_LIMIT)
                .then()
                .statusCode(200);
    }

    /**
     * 4. Check the productId is in descending order
     */
    @Test
    public void testGetProductInDescendingOrder() {
        Response resp = given()
                .pathParam("order", "desc")
                .when()
                .get(Routes.GET_PRODUCT_SORTED)
                .then()
                .statusCode(200)
                .extract().response();
        List<Integer> productIds = resp.jsonPath().getList("id", Integer.class);
        assertThat(isSortedDescending(productIds), is(true));
    }

    /**
     * 5. Check the productId is in Ascending order
     */
    @Test
    public void testGetProductInAscendingOrder() {
        Response resp = given()
                .pathParam("order", "asc")
                .when()
                .get(Routes.GET_PRODUCT_SORTED)
                .then()
                .statusCode(200)
                .extract().response();
        List<Integer> productIds = resp.jsonPath().getList("id", Integer.class);
        assertThat(isSortedAscending(productIds), is(true));
    }

    /**
     * 6. get products for all categories
     */
    @Test
    public void getProductByAllCategories() {
        given()
                .when()
                .get(Routes.GET_ALL_CATEGORIES)
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    /**
     * 7. get products for specific category
     */
    @Test
    public void testGetProductByCategory() {
        given()
                .pathParam("category", "jewelery")
                .when()
                .get(Routes.GET_PRODUCTS_BY_CATEGORIES)
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .body("category", everyItem(notNullValue()))
                .body("category", everyItem(equalTo("jewelery")));
    }

    /**
     * 8. creating new product
     */
    @Test
    public void testAddNewProduct() {
        Product newProductContent = Payload.productPayload();
        int ProID = given()
                .contentType(ContentType.JSON)
                .body(newProductContent)
                .when()
                .post(Routes.CREATE_PRODUCT)
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("title", equalTo(newProductContent.getTitle()))
                .extract().jsonPath().getInt("id");
    }

    /**
     * 9. update an existing product
     */
    @Test
    public void testUpdateProductById() {
        int updateProductId = configReader.getIntProperty("productId");
        Product updateProductBody = Payload.productPayload();
        given()
                .contentType(ContentType.JSON)
                .body(updateProductBody)
                .pathParam("id", updateProductId)
                .when()
                .put(Routes.UPDATE_PRODUCT)
                .then()
                .statusCode(200)
                .body("title", equalTo(updateProductBody.getTitle()));
    }

    /**
     * 10. delete the product by id
     */
    @Test
    public void testDeleteProductById() {
        int deleteProductId = configReader.getIntProperty("productId");

        given()
                .pathParam("id", deleteProductId)
                .when()
                .delete(Routes.DELETE_PRODUCT)
                .then()
                .statusCode(200);
    }

}