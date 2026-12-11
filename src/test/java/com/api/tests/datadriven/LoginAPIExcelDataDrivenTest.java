package com.api.tests.datadriven;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.lessThan;

import java.io.IOException;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.api.constant.Role;
import com.api.request.model.UserCredentials;
import com.api.services.AuthServices;
import com.api.utils.AuthTokenProvider;
import com.api.utils.ConfigManager;
import com.api.utils.SpecUtils;
import com.dataprovider.api.bean.UserBean;

import io.restassured.http.ContentType;
import io.restassured.http.Header;
import io.restassured.module.jsv.JsonSchemaValidator;

public class LoginAPIExcelDataDrivenTest {
	
	private AuthServices authService;
	@BeforeMethod(description="Setting up the Auth service reference")
	public void setup() {
		authService=new AuthServices();
	}
	

	@Test(
		    description = "Verify if the login api is working for user iamfd",
		    groups = { "api", "regression", "datadriven" },
		    dataProviderClass = com.dataprovider.DataProviderUtils.class,
		    dataProvider = "LoginAPIDataProvider"
		)
	public void loginAPITest(UserBean userbean) throws IOException {
		authService.login(userbean)
		.then().spec(SpecUtils.reponseSpec_ok()).time(lessThan(10000L)).and()
				.body("message", equalTo("Success")).and()
				.body(JsonSchemaValidator.matchesJsonSchemaInClasspath("response-schema/LoginResponseSchema.json"));

	}

}
