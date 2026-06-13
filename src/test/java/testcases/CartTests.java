package testcases;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import payloads.Payload;
import pojo.Cart;
import routes.Routes;

import java.lang.annotation.Repeatable;
import java.util.List;

import static io.restassured.RestAssured.given;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class CartTests extends BaseClass {

    @Test
    public void testGetAllCarts() {
        given()
                .when()
                .get(Routes.GET_ALL_CARTS)
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0));
    }

    @Test
    public void testGetCartById() {
        int cartId = configReader.getIntProperty("cartId");
        given()
                .pathParam("id", cartId)
                .when()
                .get(Routes.GET_CART_BY_ID)
                .then()
                .statusCode(200)
                .body("id", equalTo(cartId));
    }

    @Test
    public void testGetCartByDateRange() {
        String startDate = configReader.getProperty("startdate");
        String endDate = configReader.getProperty("enddate");

        Response response = given()
                .pathParam("startdate", startDate)
                .pathParam("enddate", endDate)
                .when()
                .get(Routes.GET_CART_BY_DATE_RANGE)
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .extract().response();
        List<String> cartDates = response.jsonPath().getList("date");
        assertThat(validateCartDatesInRange(cartDates, startDate, endDate), is(true));
    }

    @Test
    public void testGetUserCart() {
        int userCartId = configReader.getIntProperty("userId");
        given()
                .pathParam("userId", userCartId)
                .when()
                .get(Routes.GET_USER_CART)
                .then()
                .statusCode(200)
                .body("userId", everyItem(equalTo(userCartId)));
    }

    @Test
    public void testGetCartWithLimit() {
        int limit = configReader.getIntProperty("limit");
        given()
                .pathParam("limit", limit)
                .when()
                .get(Routes.GET_CARTS_WITH_LIMIT)
                .then()
                .statusCode(200)
                .body("size()", lessThanOrEqualTo(limit));
    }

    @Test
    public void testGetCartInDescOrder() {
        Response response = given()
                .pathParam("order", "desc")
                .when()
                .get(Routes.GET_CARTS_SORTED)
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .extract().response();

        List<Integer> cartIds = response.jsonPath().getList("id");
        assertThat(isSortedDescending(cartIds), is(true));
    }

    @Test
    public void testGetCartInAscOrder() {
        Response response = given()
                .pathParam("order", "asc")
                .when()
                .get(Routes.GET_CARTS_SORTED)
                .then()
                .statusCode(200)
                .body("size()", greaterThan(0))
                .extract().response();

        List<Integer> cartIds = response.jsonPath().getList("id");
        assertThat(isSortedAscending(cartIds), is(true));
    }

    @Test
    public void testCreateNewCart() {
        int id = configReader.getIntProperty("userId");
        Cart createCartPayload = Payload.cartPayload(id);
        given()
                .contentType(ContentType.JSON)
                .body(createCartPayload)
                .when()
                .post(Routes.CREATE_CART)
                .then()
                .statusCode(201)
                .body("id", notNullValue())
                .body("userId", notNullValue())
                .body("products.size()", greaterThan(0));
    }

    @Test
    public void testUpdateCart() {
        int userId = configReader.getIntProperty("userId");
        int cartId = configReader.getIntProperty("cartId");
        Cart updateCart = Payload.cartPayload(userId);

        given()
                .pathParam("id", cartId)
                .contentType(ContentType.JSON)
                .body(updateCart)
                .when()
                .put(Routes.UPDATE_CART)
                .then()
                .statusCode(200)
                .body("id", notNullValue())
                .body("userId", notNullValue())
                .body("products.size()", equalTo(1));
    }

    @Test
    public void testDeleteCart() {
        int cartId = configReader.getIntProperty("cartId");
        given()
                .pathParam("id", cartId)
                .when()
                .delete(Routes.DELETE_CART)
                .then()
                .statusCode(200);
    }
}