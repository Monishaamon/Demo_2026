package stepDefinitions;

import static io.restassured.RestAssured.given;
import static org.testng.Assert.assertEquals;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utils;

public class stepDefinition extends Utils {
	RequestSpecification req;
	ResponseSpecification resOutput;
	Response response;
	static String placeId;
	TestDataBuild data = new TestDataBuild();

	@Given("Add Place Payload with {string} {string} {string}")
	public void add_place_payload_with(String name, String language, String address) throws IOException {
		req = given().spec(requestSpecification()).body(data.addPlacePayload(name, language, address));
	}

	@When("User calls {string} with {string} using request")
	public void user_calls_with_using_request(String resource, String httpMethod) {
		// constructor will call the resource of value which we pass
		APIResources resourceAPI = APIResources.valueOf(resource);
		String resourcePath = resourceAPI.getResource();
		resOutput = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		if (httpMethod.equals("post")) {
			response = req.when().post(resourcePath);
		} else if (httpMethod.equals("get")) {
			response = req.when().get(resourcePath);
		}
		System.out.println(resourcePath);
	}

	@Then("The API call got success with status code {int}")
	public void the_api_call_got_success_with_status_code(Integer int1) {
		assertEquals(response.getStatusCode(), 200);
	}

	@Then("{string} in response body is {string}")
	public void in_response_body_is(String keyValue, String expectedValue) {
		assertEquals(getJsonPath(response, keyValue), expectedValue);
	}

	@Then("place_ID created maps to {string} using {string}")
	public void place_id_created_maps_to_using(String expectedName, String resource) throws IOException {
		placeId = getJsonPath(response, "place_id");
		req = given().spec(requestSpecification()).queryParam("place_id", placeId);
		user_calls_with_using_request(resource, "get");
		String actualName = getJsonPath(response, "name");
		System.out.println("Name:" +actualName);
		assertEquals(actualName, expectedName);
	}

	@Given("Delete Place Payload")
	public void delete_place_payload() throws IOException {
		req = given().spec(requestSpecification()).body(data.deletePlacePayload(placeId));
		System.out.println("Code Push is wrong");
	}

}
