package com.api.test;

import com.api.Base.AuthService;
import com.api.model.request.SignUpRequest;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AccountCreationTest {
    @Test(description = "Verify if account creation is working")
    public void accountCreationTest() {
        // Implementation for account creation test goes here
        SignUpRequest signUpRequest=new SignUpRequest.Builder().setUsername("Dazhbog")
                .setPassword("password123")
                .setEmail("brajib245@gmail.com")
                .setFirstName("Rajib")
                .setLastName("Kumar")
                .setMobileNumber("1234567890")
                .build();
        AuthService authService=new AuthService();
        Response response =authService.signUp(signUpRequest);
        System.out.println(response.asString());
        Assert.assertEquals(response.asString(),"User registered successfully!");
        Assert.assertEquals(response.getStatusCode(),200);

    }
}
