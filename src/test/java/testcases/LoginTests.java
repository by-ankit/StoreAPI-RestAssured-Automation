package testcases;

import io.restassured.http.ContentType;
import org.testng.annotations.Test;
import payloads.Payload;
import pojo.Login;
import routes.Routes;

import static io.restassured.RestAssured.given;
import static org.hamcrest.MatcherAssert.assertThat;
import static org.hamcrest.Matchers.*;

public class LoginTests extends BaseClass {
    @Test
    public void testInvalidUserLogin() {

        Login newLogin = Payload.loginPayload();
        given()
                .contentType(ContentType.JSON)
                .body(newLogin)
                .when()
                .post(Routes.AUTH_LOGIN)
                .then()
                .statusCode(401)
                .body(equalTo("username or password is incorrect"));


    }

    @Test
    public void testValidUserLogin() {
        String usernameForValidLogin = configReader.getProperty("username");
        String passwordForValidLogin = configReader.getProperty("password");
        Login login = new Login(usernameForValidLogin,passwordForValidLogin);

        given()
                .contentType(ContentType.JSON)
                .body(login)
                .when()
                .post(Routes.AUTH_LOGIN)
                .then()
                .statusCode(201)
                .body("token",notNullValue());
    }

}