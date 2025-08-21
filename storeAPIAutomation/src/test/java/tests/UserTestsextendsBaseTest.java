package tests;

import base.BaseTest;
import endpoints.Routes;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.testng.annotations.*;
import payloads.UserPayload;
import utilities.LogHelper;

import static io.restassured.RestAssured.*;

public class UserTestsextendsBaseTest extends BaseTest {
    org.apache.logging.log4j.Logger logger;
    UserPayload user;

    @BeforeClass
    public void setup() {
        logger = LogHelper.getLogger(UserTestsextendsBaseTest.class);

        user = new UserPayload();
        user.id = 101;
        user.username = "testuser";
        user.firstName = "Test";
        user.lastName = "User";
        user.email = "Dinesh@example.com";
        user.password = "pass123";
        user.phone = "7743971111";
        user.userStatus = 1;

        test = extent.createTest("User CRUD Operations Test");
    }

    @Test(priority = 1)
    public void createUser() {
        logger.info("Creating user...");
        Response res = given()
                .contentType(ContentType.JSON)
                .body(user)
                .when()
                .post(Routes.post_user_url);

        res.then().statusCode(200);
        test.pass("User created successfully");
    }

    @Test(priority = 2)
    public void getUser() {
        logger.info("Fetching user...");
        Response res = given()
                .pathParam("username", user.username)
                .when()
                .get(Routes.get_user_url);

        res.then().statusCode(200);
        test.pass("User fetched successfully");
    }

    @Test(priority = 3)
    public void updateUser() {
        user.firstName = "UpdatedName";
        Response res = given()
                .contentType(ContentType.JSON)
                .pathParam("username", user.username)
                .body(user)
                .when()
                .put(Routes.put_user_url);

        res.then().statusCode(200);
        test.pass("User updated successfully");
    }

    @Test(priority = 4)
    public void deleteUser() {
        Response res = given()
                .pathParam("username", user.username)
                .when()
                .delete(Routes.delete_user_url);

        res.then().statusCode(200);
        test.pass("User deleted successfully");
    }
}
