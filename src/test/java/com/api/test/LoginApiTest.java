package com.api.test;

import com.api.Base.AuthService;
import com.api.models.response.LoginResponse;
import com.api.model.request.LoginRequest;
import io.restassured.response.Response;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

@Listeners(com.api.listeners.TestListener.class)
public class LoginApiTest {
    @Test(description = "Verify if login is working")
    public void loginTest() {
        AuthService service = new AuthService();
        LoginRequest loginRequest = new LoginRequest("rajib", "rajibb1234");
        Response response = service.login(loginRequest);
        LoginResponse loginresponse = response.as(LoginResponse.class);
        // Print response details
        System.out.println("Id is: "+loginresponse.getId());
        //Print response Body
        System.out.println("Response Body: " + response.asPrettyString());
        //Print status code
        System.out.println("Status Code: " + response.getStatusCode());
    }
}
