package oAuthAndJsoSerial;

import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import static io.restassured.RestAssured.get;
import static io.restassured.RestAssured.given;

public class oAuthTest {

    public static void main(String[] args) {
        String[] courseTitles = {"Selenium Webdriver Java","Cypress","Protractor"};

        String response = given()
                .formParam("client_id","692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
                .formParam("client_secret","erZOWM9g3UtwNRj340YYaK_W")
                .formParam("grant_type","client_credentials")
                .formParam("scope","trust")
                .when().log().all()
                .post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();

        System.out.println(response);
        JsonPath jsonPath = new JsonPath(response);
        String accessToken = jsonPath.getString("access_token");

        GetCourses gc = given()
                .queryParam("access_token",accessToken)
                .when().log().all()
                .get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(GetCourses.class);

        System.out.println(gc.getLinkedIn());
        System.out.println(gc.getInstructor());
        System.out.println(gc.getCourses().getApi().get(1).getCourseTitle());

        List<Api> apiCourses = gc.getCourses().getApi();
        for(int i = 0; i<apiCourses.size(); i++){
            if(apiCourses.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing")){
                System.out.println(apiCourses.get(i).getPrice());
            }
        }

        for(int k=0; k<gc.getCourses().getWebAutomation().size();k++){
            System.out.println(gc.getCourses().getWebAutomation().get(k).getCourseTitle());
        }

        List<WebAutomation> webA = gc.getCourses().getWebAutomation();
        ArrayList<String> a = new ArrayList<>();
        for(int j = 0; j<webA.size(); j++){
            System.out.println(webA.get(j).getCourseTitle());
            a.add(webA.get(j).getCourseTitle());
        }
        List<String> expectedList = Arrays.asList(courseTitles);
        Assert.assertTrue(a.equals(expectedList));
    }
}
