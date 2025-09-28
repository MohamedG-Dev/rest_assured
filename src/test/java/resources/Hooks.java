package resources;

import java.io.IOException;

import io.cucumber.java.Before;
import stepDefinitions.AddPlaceStepDefinition;

public class Hooks {

	@Before("@deletePlace")
	public void beforeScenario() throws IOException {
		AddPlaceStepDefinition addPlaceStepDef = new AddPlaceStepDefinition();
		if (AddPlaceStepDefinition.place_id == null) {
			addPlaceStepDef.add_place_payload_with("55", "30, vertical layout, xyz", "Spanish", "(+44) 789 675 4422",
					"https://rahulshettyacademy.com", "EastSide house", "lebanon", "mall", "-39.384595", "34.563718");
			addPlaceStepDef.user_calls_with_http_request("AddPlaceAPI", "POST");
			addPlaceStepDef.verify_place_id_created_maps_to_using("EastSide house", "GetPlaceAPI");
		}
	}
}
