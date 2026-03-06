package Maps;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

import java.util.ArrayList;
import java.util.List;

import static io.restassured.RestAssured.given;

public class MapTests {

    public static void main(String[] args) {

         RequestSpecification req = new RequestSpecBuilder()
                .setContentType(ContentType.JSON)
                .setBaseUri("https://rahulshettyacademy.com")
                .addQueryParam("key","qaclick123")
                .build();

        ResponseSpecification res = new ResponseSpecBuilder()
                 .expectContentType(ContentType.JSON)
                 .expectStatusCode(200).build();


    AddPlace addPlace = new AddPlace();
    addPlace.setAccuracy(50);
    addPlace.setAddress("29, side layout, cohen 09");
    addPlace.setLanguage("French-IN");
    addPlace.setWebsite("http://google.com");
    addPlace.setPhone_number("(+91) 983 893 3937");
    addPlace.setName("Frontline house");

        List<String> myList = new ArrayList<>();
        myList.add("shoe park");
        myList.add("shop");
        addPlace.setTypes(myList);

        Location location = new Location();
        location.setLat(-38.383494);
        location.setLng(33.427362);
        addPlace.setLocation(location);

        RequestSpecification response = given()
                .spec(req)
                .body(addPlace);

        Response response1 = response.when()
                .post("/maps/api/place/add/json")
                .then().spec(res)
                .extract().response();

        String responseString = response1.asString();
        System.out.println(responseString);
}}
