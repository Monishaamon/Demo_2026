package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.serialize.GoogleMap;
import pojo.serialize.Location;

public class TestDataBuild {

	public GoogleMap addPlacePayload(String name, String language, String address) {
		GoogleMap gm = new GoogleMap();
		Location l = new Location();
		l.setLat(-38.38349);
		l.setLng(33.427362);

		gm.setLocation(l);
		gm.setAccuracy(50);
		gm.setName(name);
		gm.setPhone_number("9876543210");
		gm.setAddress(address);
		List<String> list = new ArrayList<String>();
		list.add("A2B");
		list.add("The Glaze");
		gm.setTypes(list);
		gm.setWebsite("www.google.com/maps");
		gm.setLanguage(language);
		return gm;

	}

	public String deletePlacePayload(String placeId) {
		return "{\r\n" + "    \"place_id\":\"" + placeId + "\"\r\n" + "}";
	}

}
