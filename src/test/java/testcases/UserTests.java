package testcases;

import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import payloads.Payload;
import pojo.User;
import routes.Routes;
import utils.ConfigReader;

import java.util.List;

import static io.restassured.RestAssured.given;

import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class UserTests extends BaseClass{
    @Test
    public void testGetAllUser() {
        given()
                .when()
                .get(Routes.GET_ALL_USERS)
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()",greaterThan(0));
    }

    @Test
    public void testGetUserById() {
        int userID = configReader.getIntProperty("userId");
        given()
                .pathParam("id",userID)
                .when()
                .get(Routes.GET_USER_BY_ID)
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()",greaterThan(0));
    }

    @Test
    public void testGetUserWithLimit() {
        int limit = configReader.getIntProperty("limit");
        given()
                .pathParam("limit",limit)
                .when()
                .get(Routes.GET_USERS_WITH_LIMIT)
                .then()
                .statusCode(200)
                .body("size()",equalTo(limit));
    }

    @Test
    public void testGetUserInDescOrder() {
        Response response = given()
                .pathParam("order","desc")
                .when()
                .get(Routes.GET_USERS_SORTED)
                .then()
                .statusCode(200)
                .extract().response();
        List<Integer> userId = response.jsonPath().getList("id",Integer.class);
        assertThat(isSortedDescending(userId),is(true));
    }

    @Test
    public void testGetUserInAscOrder() {
        Response response = given()
                .pathParam("order","asc")
                .when()
                .get(Routes.GET_USERS_SORTED)
                .then()
                .statusCode(200)
                .extract().response();
        List<Integer> userId = response.jsonPath().getList("id",Integer.class);
        assertThat(isSortedAscending(userId),is(true));
    }

    @Test
    public void testCreateNewUser() {
        User createUserPayload = Payload.userPayload();
        int id = given()
                .contentType(ContentType.JSON)
                .body(createUserPayload)
                .when()
                .post(Routes.CREATE_USER)
                .then()
                .statusCode(201)
                .body("id",notNullValue())
                .extract().jsonPath().getInt("id");
    }

    @Test
    public void testUpdateUser() {
        User updatePayload = Payload.userPayload();
        int updateUserId = configReader.getIntProperty("userId");
        given()
                .contentType(ContentType.JSON)
                .body(updatePayload)
                .pathParam("id",updateUserId)
                .when()
                .put(Routes.UPDATE_USER)
                .then()
                .statusCode(200)
                .body("username",equalTo(updatePayload.getUsername()));
    }

    @Test
    public void testDeleteUser() {
        int deleteUserId = configReader.getIntProperty("userId");
        given()
                .pathParam("id",deleteUserId)
                .when()
                .delete(Routes.DELETE_USER)
                .then()
                .statusCode(200);
    }

}