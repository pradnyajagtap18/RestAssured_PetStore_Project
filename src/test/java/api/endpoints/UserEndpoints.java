package api.endpoints;

import static io.restassured.RestAssured.given;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

      // Your User POJO class

public class UserEndpoints {

    public static Response createUser(User payload ) {

        Response response = given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body(payload)
            .when()
                .post(Route.post_url);
        response.then().log().all();
        return response;
    }
}
