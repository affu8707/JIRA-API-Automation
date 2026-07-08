package JIRAAPITesting.JIRAAPITESTING;

import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;

import java.io.File;

public class BugTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RestAssured.baseURI = "https://mohdafnanqa.atlassian.net/";

		String createIssueResponse = given().header("Content-Type", "application/json")
				.header("Authorization", "Basic Auth").body(payload.addJson()).when().post("rest/api/3/issue").then()
				.log().all().assertThat().statusCode(201).extract().response().asString();

		JsonPath js = new JsonPath(createIssueResponse);
		String issueId = js.getString("id");

		System.out.println(issueId);

		// Add attachment

		given().header("X-Atlassian-Token", "no-check")
				.header("Authorization", "Basic Auth").pathParam("key", issueId)
				.multiPart("file", new File("c://screenshot.png")).log().all().when()
				.post("rest/api/3/{key}/attachments").then().log().all().assertThat().statusCode(200);

	}

}
