package api.endpoints;

import static io.restassured.RestAssured.*;

import java.util.ResourceBundle;

import api.payload.User;
import io.restassured.http.ContentType;
import io.restassured.response.Response;

//UserEndPoints.java:
// Created to perform Create, Read, Update, Delete requests to user API (CRUD)

public class UserEndPoints2 {
	
	//method created for getting URLs from properties file
	static ResourceBundle getURL()
	{
		ResourceBundle routes=ResourceBundle.getBundle("routes");	//To load properties file 
		return routes;												//"routes" <-- Name of properties file
	}
	
	public static Response createUser(User payload)
	{
		String post_url= getURL().getString("post_url");
		
	      Response response= 
	      given()
	      	.contentType(ContentType.JSON)
	      	.accept(ContentType.JSON)
	      	.body(payload)
	      	
	      .when()
	      	.post(post_url);
	      
	      return response;
	}
	
	public static Response readUser(String userName)
	{
		String get_url= getURL().getString("get_url");
		
	      Response response= 
	      given()
	      	.pathParam("username", userName)
	      	
	      .when()
	      	.post(get_url);
	      
	      return response;
	}
	
	public static Response updateUser(String userName, User payload)
	{
		String put_url= getURL().getString("put_url");
		
	      Response response= 
	      given()
	      	.contentType(ContentType.JSON)
	      	.accept(ContentType.JSON)
	      	.body(payload)
	      	.pathParam("username", userName)
	      	
	      .when()
	      	.post(put_url);
	      
	      return response;
	}
	
	public static Response deleteUser(String userName)
	{
		String delete_url= getURL().getString("delete_url");
		
	      Response response= 
	      given()
	      	.pathParam("username", userName)
	      	
	      .when()
	      	.post(delete_url);
	      
	      return response;
	}
	
}
