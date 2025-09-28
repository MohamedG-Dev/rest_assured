package learning.GraphQL;

import static io.restassured.RestAssured.given;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;

public class GraphQLScript {

	public static void main(String[] args) {
		//Query Script
		String requestBody = "{\"query\":\"query($characterId:Int!, $episodeId:Int!){\\n  character(characterId: $characterId) {\\n    name\\n    gender\\n    status\\n    id\\n  }\\n  location(locationId: 24505) {\\n    name\\n    dimension\\n  }\\n  episode(episodeId: $episodeId) {\\n    name\\n    episode\\n  }\\n  characters(filters: {name: \\\"Rahul\\\"}) {\\n    info {\\n      count\\n    }\\n    result {\\n      id\\n      name\\n      type\\n    }\\n  }\\n  episodes(filters:{episode:\\\"hulu\\\"}){\\n    result{\\n      id\\n      name\\n      air_date\\n      episode\\n    }\\n  }\\n}\\n\",\"variables\":{\"characterId\":17652,\"episodeId\":16563}}";
		String response = given().log().all().header("Content-Type", "application/json").body(requestBody).when()
				.post("https://rahulshettyacademy.com/gq/graphql").then().extract().response().asString();
		System.out.println(response);
		JsonPath json = new JsonPath(response);
		System.out.println(json.getString("data.character.name"));
		String characterName = json.getString("data.character.name");
		Assert.assertEquals(characterName, "Arthur Shelby");
		
		//Mutation Script
		String charactername = "Linda Shelby";
		String locationname = "Trafford";
		String episodename ="Checkmate";
		String mutationRequestBody="{\"query\":\"mutation($locationName:String!,$characterName:String!,$episodeName:String!){\\n  createLocation(location:{name:$locationName,type:\\\"North Side\\\",dimension:\\\"4567.4567\\\"}){\\n    id\\n  }\\n  createCharacter(character:{name:$characterName, type:\\\"Supporting Role\\\", status:\\\"Alive\\\",species:\\\"human\\\",gender:\\\"Male\\\",image:\\\"Shelby Image\\\",originId:24504,locationId:24504}){\\n    id\\n  }\\n  createEpisode(episode:{name:$episodeName,air_date:\\\"19/09/2025\\\",episode:\\\"02\\\"}){\\n    id\\n  }\\n  deleteLocations(locationIds:[24501,24502]){\\n    locationsDeleted\\n  }\\n}\",\"variables\":{\"locationName\":\""+locationname+"\",\"characterName\":\""+charactername+"\",\"episodeName\":\""+episodename+"\"}}";
		String mutationResponse=given().log().all().header("Content-Type","application/json").body(mutationRequestBody).when().post("https://rahulshettyacademy.com/gq/graphql")
		.then().extract().response().asString();
		System.out.println(mutationRequestBody);
		JsonPath mutationJsonPath = new JsonPath(mutationResponse);
		String locationID = mutationJsonPath.getString("data.createLocation.id");
		System.out.println("locationID:=>"+locationID);
		String characterID = mutationJsonPath.getString("data.createCharacter.id");
		System.out.println("CharacterID:=>"+characterID);
		String episodeID = mutationJsonPath.getString("data.createEpisode.id");
		System.out.println("Episode ID:=> "+episodeID);
	}

}
