package starter.basic;

import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.rest.interactions.Post;
import org.junit.jupiter.api.Test;

public class BasicSerenity {

    @Test
    public void verifyCreateProject(){
        Actor ade = Actor.named("Ade")
                .whoCan(CallAnApi.at("https://todo.ly/"));

        ade.attemptsTo(
                Post.to("/api/projects.json")
                        .with(
                                requestSpecification ->  requestSpecification.given()
                                        .auth()
                                        .preemptive()
                                        .basic("aabravoc@gmail.com","12345")
                                        .body("{\n" +
                                                " \"Content\":\"TestAPI2\",\n" +
                                                " \"Icon\":1\n" +
                                                "}\n")
                                        .log().all()
                        )
        );

        SerenityRest.lastResponse().then().log().all();
    }
}
