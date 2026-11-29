Feature: Validating Place API's

@AddPlace @Regression
Scenario Outline: Verify if Place is being sucessfully added using AddPlaceAPI
Given Add Place Payload with "<name>" "<language>" "<address>"
When User calls "addPlaceAPI" with "post" using request
Then The API call got success with status code 200
And "status" in response body is "OK"
And "scope" in response body is "APP"
And place_ID created maps to "<name>" using "getPlaceAPI"

Examples:

|name |language |address |
|Laya | Tamil| M6, Intown Apartment|
|Monisha|English|No.10, Dubai main road, Dubai|
| AK | Spanish | Pura Vida, Costa Rica|
| Suriya | Hindi | Taj hotel, Mumbai|
| Vijay | Malayalam | Munnar, Kerala|


@DeletePlace
Scenario: Verify if Delete Place functionality is working
Given Delete Place Payload
When User calls "deletePlaceAPI" with "post" using request
Then The API call got success with status code 200
And "status" in response body is "OK"