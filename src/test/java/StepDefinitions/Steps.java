package StepDefinitions;

import Utils.ApiClient;
import Utils.JsonReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class Steps
{
    //ApiClient apirequest = new ApiClient();

    @Given("User needs to load the base url and Body")
    public void user_needs_to_load_the_base_url_and_body()
    {
        System.out.println("*******************************************LOADED**************************************");
    }
    @When("User needs to send the post request to add the pet to the store with endpoint {string}")
    public void user_needs_to_send_the_post_request_to_add_the_pet_to_the_store_with_endpoint(String endpoint)
    {
        JsonReader body1 = new JsonReader("src/test/resources/PayLoads/TestData1.json");
        System.out.println(body1.getJsonString());
        ApiClient.post(endpoint, body1.getJsonString());
    }
    @Then("User needs to verify the status code {int}")
    public void user_needs_to_verify_the_status_code(Integer ExpectedStatusCode)
    {
        Assert.assertEquals(200,ExpectedStatusCode);
    }
}
