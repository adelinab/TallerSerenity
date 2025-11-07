package starter.stepdefinitions;

import io.cucumber.java.Before;
import io.cucumber.java.ParameterType;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.response.Response;
import net.serenitybdd.core.Serenity;
import net.serenitybdd.rest.SerenityRest;
import net.serenitybdd.screenplay.Actor;
import net.serenitybdd.screenplay.actors.OnStage;
import net.serenitybdd.screenplay.actors.OnlineCast;
import net.serenitybdd.screenplay.rest.abilities.CallAnApi;
import net.serenitybdd.screenplay.rest.interactions.Delete;
import net.serenitybdd.screenplay.rest.interactions.Get;
import net.serenitybdd.screenplay.rest.interactions.Post;
import net.serenitybdd.screenplay.rest.interactions.Put;
import org.junit.jupiter.api.Assertions;

public class MyStepdefs {
    Response response;

    @Given("{actor} is a user on todo.ly")
    public void joseIsAnUserOnTodoLy(Actor actor) {
        actor.whoCan(CallAnApi.at("https://todo.ly"));
    }

    @When("{actor} creates an item with {string}")
    public void heCreatesAnItemWith(Actor actor,String nameItem) {
        actor.attemptsTo(
                Post.to("/api/items.json")
                        .with(
                                requestSpecification -> requestSpecification.given()
                                        .auth()
                                        .preemptive()
                                        .basic("aabravoc@gmail.com","12345")
                                        .body("{\n" +
                                                " \"Content\":\""+nameItem+"\",\n" +
                                                "}\n")
                                        .log().all()
                        )
        );
        SerenityRest.lastResponse().then().log().all();
        response = SerenityRest.lastResponse();
        int id = response.then().extract().path("Id");
        Serenity.setSessionVariable("lastItemId").to(id);
    }

    @Then("{actor} should see the item {string}")
    public void heShouldSeeTheItem(Actor actor,String nameItem) {
        response.then().log().all();
        String actualResult = response.then().extract().path("Content");
        System.out.println(" *************** nameItem = " + actualResult);
        Assertions.assertEquals(nameItem,actualResult);
    }

    @Then("{actor} should see the item as deleted {string}")
    public void heShouldSeeTheDeletedItem(Actor actor,String deleted) {
        response.then().log().all();
        boolean deletedResponse = response.then().extract().path("Deleted");
        boolean expected = Boolean.parseBoolean(deleted);
        System.out.println(" *************** deleted = " + deletedResponse);
        Assertions.assertEquals(expected,deletedResponse);
    }

    @When("{actor} updates an item with {string}")
    public void heUpdatesAnItemWith(Actor actor,String nameItem) {

        int idItem = Serenity.sessionVariableCalled("lastItemId");
        System.out.println(" ** heUpdatesAnItemWith **** idItem = " + idItem);
        actor.attemptsTo(
                Put.to("/api/items/"+idItem+".json")
                        .with(
                                requestSpecification -> requestSpecification.given()
                                        .auth()
                                        .preemptive()
                                        .basic("aabravoc@gmail.com","12345")
                                        .body("{\n" +
                                                " \"Content\":\""+nameItem+"\",\n" +
                                                "}\n")
                                        .log().all()
                        )
        );
        SerenityRest.lastResponse().then().log().all();
        response = SerenityRest.lastResponse();
    }

    @When("{actor} gets the item that was last updated")
    public void heGetsAnItem(Actor actor) {

        int idItem = Serenity.sessionVariableCalled("lastItemId");
        System.out.println(" ** heGetsAnItem **** idItem = " + idItem);
        actor.attemptsTo(
                Get.resource("/api/items/"+idItem+".json")
                        .with(
                                requestSpecification -> requestSpecification.given()
                                        .auth()
                                        .preemptive()
                                        .basic("aabravoc@gmail.com","12345")
                                        .body("")
                                        .log().all()
                        )
        );
        SerenityRest.lastResponse().then().log().all();
        response = SerenityRest.lastResponse();
    }

    @When("{actor} deletes the item that was last updated")
    public void heDeletesAnItem(Actor actor) {

        int idItem = Serenity.sessionVariableCalled("lastItemId");
        System.out.println(" ** heDeletesAnItem **** idItem = " + idItem);
        actor.attemptsTo(
                Delete.from("/api/items/"+idItem+".json")
                        .with(
                                requestSpecification -> requestSpecification.given()
                                        .auth()
                                        .preemptive()
                                        .basic("aabravoc@gmail.com","12345")
                                        .body("")
                                        .log().all()
                        )
        );
        SerenityRest.lastResponse().then().log().all();
        response = SerenityRest.lastResponse();
    }

    @ParameterType(".*")
    public Actor actor(String name) {
        return OnStage.theActorCalled(name);
    }

    @Before
    public void setTheStage() {
        OnStage.setTheStage(new OnlineCast());
    }
}
