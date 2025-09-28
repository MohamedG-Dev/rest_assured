Feature: Validating Place APIs
	@addPlace @regression
  Scenario Outline: Verify if place is being successfully added using AddPlace api
    Given Add place payload with "<accuracy>" "<address>" "<language>" "<phone_number>" "<website>" "<name>" "<type1>" "<type2>" "<latitude>" "<longitude>"
    When user calls "AddPlaceAPI" with "POST" http request
    Then API call is successful and status code 200
    And "status" in response is "OK"
    And "scope" in response is "APP"
    And verify place_id created maps to "<name>" using "GetPlaceAPI"

    Examples: 
      | accuracy | address                   | language  | phone_number       | website                        | name            | type1     | type2 | latitude   | longitude |
      |       50 | 29, side layout, cohen 09 | French-IN | (+91) 983 893 3937 | https://rahulshettyacademy.com | Frontline house | shoe park | shop  | -38.383494 | 33.427392 |

  #|55				|30, vertical layout, xyz	|Spanish		|(+44) 789 675 4422	|https://rahulshettyacademy.com	|EastSide house		|lebanon	|mall	|-39.384595	|34.563718	|
  @deletePlace @regression
  Scenario: Verify if delete functionality is working
    Given Delete place payload
    When user calls "DeletePlaceAPI" with "POST" http request
    Then API call is successful and status code 200
    And "status" in response is "OK"
