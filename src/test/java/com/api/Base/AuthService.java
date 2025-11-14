package com.api.Base;

import com.api.model.request.LoginRequest;
import com.api.model.request.SignUpRequest;
import io.restassured.response.Response;

import java.util.HashMap;

import static io.restassured.RestAssured.given;

public class AuthService  extends BaseService {
    private static final String BASE_Path="/api/auth/";
    public Response login(LoginRequest payload){
        return postRequest(payload,BASE_Path+ "login");
    }
    public Response signUp(SignUpRequest payload){
        return postRequest(payload,BASE_Path+ "signup");
    }
    public Response forgotPassword(String email){
        HashMap<String,String> payload=new HashMap<>();
        payload.put("email",email);
        return postRequest(payload,BASE_Path+ "forgot-password");
    }


}
