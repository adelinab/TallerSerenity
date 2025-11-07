package starter.tasks;

import io.restassured.RestAssured;
import io.restassured.response.Response;
import net.serenitybdd.annotations.Step;
import org.junit.jupiter.api.Test;

public class ProjectSteps {

    Response response;
/*
    @Step
    public void createProject (String name){
        response = RestAssured.given()
                .auth()
                .preemptive()
                .basic("a@gmail.com","12345")
                .body("{\n" +
                        " \"Content\":\""+name+"\",\n" +
                        " \"Icon\":4\n" +
                        "}\n")
                .log().all()
                .when()
                .post("https://todo.ly/api/projects.json");
        response.then().log().all();
    }
    @Step
    public void verifyStatusCode (int statusCode){
        response.then().statusCode(statusCode);
    }

    @Step
    public void verifyProjectName (String name){
        response.then().assertThat().body("Content", org.hamcrest.Matchers.equalTo(name));
    }

 */
}
