package stepDefinitions;

import io.cucumber.java.en.*;
import debugdriveshowdown.GithubLogin;
import org.testng.Assert;

public class LoginSteps {

    String actualResult;

    @Given("user enters username {string} and password {string}")
    public void user_enters_credentials(String username, String password) throws Exception {
        actualResult = GithubLogin.credentialsLogin(username, password);
    }

    @When("login is attempted")
    public void login_attempted() {
        // Already executed in Given step
    }

    @Then("system should return {string}")
    public void system_should_return(String expectedResult) {
        Assert.assertEquals(actualResult, expectedResult);
    }
}
