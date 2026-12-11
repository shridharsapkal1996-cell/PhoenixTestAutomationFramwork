package com.api.services;

import static io.restassured.RestAssured.given;

import com.api.request.model.UserCredentials;
import com.api.utils.SpecUtils;
import com.dataprovider.api.bean.UserBean;

import io.restassured.response.Response;

public class AuthServices {
	// Service class !! it is going to hold the APIs that belongs to the auth

	private static final String LOGIN_ENDPOINT = "/login";

	public Response login(UserBean userbean) {
		Response response =given()
		   .spec(SpecUtils.requestSpec(userbean))
           .when()
           .post("LOGIN_ENDPOINT");
		
		return response;  
		
		
		
	}

	public Response login(UserCredentials userCredentials) {
		// TODO Auto-generated method stub
		return null;
	}

	

}
