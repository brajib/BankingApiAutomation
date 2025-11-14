package com.api.test;

import com.api.Base.AuthService;
import com.api.Base.UserProfileManagementService;
import com.api.model.request.LoginRequest;
import com.api.model.request.ProfileRequest;
import com.api.models.response.LoginResponse;
import com.api.models.response.UserProfileResponse;
import io.restassured.response.Response;
import org.testng.Assert;
import org.testng.annotations.Test;

public class UpdateProfileTest {
    @Test(description = "Verify if update profile request is working")
    public void updateProfileTest() {
        AuthService authService = new AuthService();
        Response response = authService.login(new LoginRequest("rajib", "rajibb1234"));
        LoginResponse loginResponse = response.as(LoginResponse.class);

        UserProfileManagementService userProfileManagementService = new UserProfileManagementService();
        response=userProfileManagementService.getUserProfile(loginResponse.getToken());
        System.out.println("Before update: "+response.asPrettyString());

        UserProfileResponse userProfileResponse=response.as(UserProfileResponse.class);
        Assert.assertEquals(userProfileResponse.getUsername(),"rajib");

        ProfileRequest profileRequest=new ProfileRequest.Builder()
                .setFirstName("Dazhbog")
                .setLastName("Kumar")
                .setEmail("dazhbog123@gmail.com")
                .setMobileNumber("9876543210")
                .build();
        response=userProfileManagementService.updateUserProfile(loginResponse.getToken(),profileRequest);
        System.out.println("After update: "+response.asPrettyString());
    }
}
