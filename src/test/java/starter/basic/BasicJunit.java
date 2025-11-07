package starter.basic;

import io.restassured.RestAssured;
import org.junit.Test;

public class BasicJunit {

    @Test
    public void createProject(){
        RestAssured.given()
                .auth()
                .preemptive()
                .basic("aabravoc@gmail.com","12345")
                .body("{\n" +
                        " \"Content\":\"TestAPI\",\n" +
                        " \"Icon\":5\n" +
                        "}\n")
                .log().all()
                .when()
                .post("https://todo.ly/api/projects.json")
                .then()
                .log().all();

    }
}
