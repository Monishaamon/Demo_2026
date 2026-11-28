package stepDefinitions;

import java.io.IOException;

import io.cucumber.java.Before;

public class Hooks {

	@Before("@DeletePlace")
	public void beforeScenario() throws IOException {
		// execute this code only when place id is null
		// write a code that will give you place id
		stepDefinition sd = new stepDefinition();
		if(stepDefinition.placeId == null) {
		sd.add_place_payload_with("Raghuvaran", "Telugu", "Guntur Karam");
		sd.user_calls_with_using_request("addPlaceAPI", "post");
		sd.place_id_created_maps_to_using("Raghuvaran", "getPlaceAPI");
	}
	}

}
