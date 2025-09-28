package resources;

import java.util.ArrayList;
import java.util.List;

import learning.cucumber.pojoClasses.AddPlace;
import learning.cucumber.pojoClasses.Location;

public class TestDataBuild {

	public AddPlace addPlacePayLoad(String accuracy, String address, String language, String phone_number,
			String website, String name, String type1, String type2, String latitude, String longitude) {
		AddPlace addPlace = new AddPlace();
		addPlace.setAccuracy(Integer.parseInt(accuracy));
		addPlace.setAddress(address);
		addPlace.setLanguage(language);
		addPlace.setPhone_number(phone_number);
		addPlace.setWebsite(website);
		addPlace.setName(name);
		List<String> myList = new ArrayList<String>();
		myList.add(type1);
		myList.add(type2);

		addPlace.setTypes(myList);
		Location l = new Location();
		l.setLat(Double.valueOf(latitude));
		l.setLng(Double.valueOf(longitude));
		addPlace.setLocation(l);
		return addPlace;
	}
}
