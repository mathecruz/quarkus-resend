package io.quarkiverse.quarkus.resend.it;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.is;

import org.junit.jupiter.api.Test;

import io.quarkus.test.junit.QuarkusTest;

@QuarkusTest
public class ResendResourceTest {

    @Test
    public void testHelloEndpoint() {
        given()
                .when().get("/resend")
                .then()
                .statusCode(200)
                .body(is("Hello resend"));
    }
}
