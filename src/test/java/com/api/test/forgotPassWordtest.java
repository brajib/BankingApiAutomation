package com.api.test;

import com.api.Base.AuthService;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class forgotPassWordtest {
    @Test(description = "Verify if forgot password functionality is working")
    public void forgotPasswordTest() {
        // Implementation for forgot password test goes here
        AuthService authService=new AuthService();
        Response response=authService.forgotPassword("brajib245@gmail.com");
        System.out.println(response.asString());
    }
}
