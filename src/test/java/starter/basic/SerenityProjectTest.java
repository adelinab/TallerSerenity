package starter.basic;

import net.serenitybdd.annotations.Steps;
import org.junit.jupiter.api.Test;
import starter.tasks.ProjectSteps;

public class SerenityProjectTest {

    @Steps
    ProjectSteps projectSteps = new ProjectSteps();

    @Test
    public void createProjectSerenity(){
        /*projectSteps.createProject("Serenity7");
        projectSteps.verifyStatusCode(200);
        projectSteps.verifyProjectName("Serenity7");*/
    }



}