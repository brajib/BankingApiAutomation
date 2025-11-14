package com.api.test;

import com.api.Base.AuthService;
import com.api.Base.UserProfileManagementService;
import com.api.model.request.LoginRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;
import io.restassured.response.Response;
import org.testng.annotations.Test;

public class getProfileRequestTest {
    @Test(description = "Verify if get profile request is working")
    public void getProfileRequestTest() {
        // Implementation for get profile request test goes here
        AuthService authService=new AuthService();
        Response response= authService.login( new LoginRequest("rajib","rajibb1234"));
        LoginResponse loginResponse=response.as(LoginResponse.class);
        System.out.println("Token is: "+loginResponse.getToken());

        UserProfileManagementService userProfileManagementService=new UserProfileManagementService();
        response= userProfileManagementService.getUserProfile(loginResponse.getToken());
        System.out.println(response.asPrettyString());
        UserProfileResponse userProfileResponse=response.as(UserProfileResponse.class);
        System.out.println("User email is: "+userProfileResponse.getUsername());
    }
}
