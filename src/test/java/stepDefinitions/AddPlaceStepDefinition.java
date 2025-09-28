package stepDefinitions;

import static io.restassured.RestAssured.given;

import java.io.IOException;

import org.testng.Assert;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import resources.APIResources;
import resources.TestDataBuild;
import resources.Utility;

public class AddPlaceStepDefinition extends Utility {
	RequestSpecification res;
	ResponseSpecification resspec;
	Response response;
	TestDataBuild testDataBuild = new TestDataBuild();
	JsonPath jsonPath;
	public static String place_id;

	@Given("Add place payload with {string} {string} {string} {string} {string} {string} {string} {string} {string} {string}")
	public void add_place_payload_with(String accuracy, String address, String language, String phone_number,
			String website, String name, String type1, String type2, String latitue, String longitude)
			throws IOException {
		res = given().spec(requestSpecification()).body(testDataBuild.addPlacePayLoad(accuracy, address, language,
				phone_number, website, name, type1, type2, latitue, longitude));
	}

	@When("user calls {string} with {string} http request")
	public void user_calls_with_http_request(String apiResource, String httpMethod) {
		APIResources resourceAPI = APIResources.valueOf(apiResource);
		System.out.println(resourceAPI.getResource());
		resspec = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		if (httpMethod.equalsIgnoreCase("POST"))
			response = res.when().post(resourceAPI.getResource()).then().spec(resspec).extract().response();
		else if(httpMethod.equalsIgnoreCase("GET"))
			response = res.when().get(resourceAPI.getResource()).then().spec(resspec).extract().response();
	}

	@Then("API call is successful and status code {int}")
	public void api_call_is_successful_and_status_code(Integer int1) {
		Assert.assertEquals(response.getStatusCode(), 200);

	}

	@Then("{string} in response is {string}")
	public void in_response_is(String expectedKey, String expectedValue) {
		Assert.assertEquals(getJsonPath(response, expectedKey), expectedValue);
	}

	@Then("verify place_id created maps to {string} using {string}")
	public void verify_place_id_created_maps_to_using(String expectedName, String apiName) throws IOException {
		place_id = getJsonPath(response, "place_id");
		res = given().spec(requestSpecification()).queryParam("place_id", place_id);
		user_calls_with_http_request(apiName, "GET");
		String name = getJsonPath(response, "name");
		Assert.assertEquals(name, expectedName);
	}
	
	@Given("Delete place payload")
	public void delete_place_payload() throws IOException {
	    res = given().spec(requestSpecification()).body(deletePlacePayloadString(place_id));
	}


}
