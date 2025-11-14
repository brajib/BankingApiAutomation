package com.api.Base;

import com.api.model.request.ProfileRequest;
import io.restassured.response.Response;

public class UserProfileManagementService extends BaseService {

    private static final String BASE_Path="/api/users/";

    public Response getUserProfile(String token){
        // Implementation for getting user profile goes here
        setAuthToken(token);
        return getRequest(BASE_Path+"/profile");
    }
    public Response updateUserProfile(String token, ProfileRequest payload){
        // Implementation for updating user profile goes here
        setAuthToken(token);
        return putRequest(payload,BASE_Path+"/profile");
    }
}
