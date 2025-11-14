package com.api.Base;

import com.api.filters.LoggingFilter;
import io.restassured.RestAssured;
import io.restassured.filter.Filter;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import java.util.List;

import static io.restassured.RestAssured.*;

public class BaseService {
    //Wrapper for base Uri
    //base uri
    //creating the request
    //handling the response
    private static final String BASE_URL="http://64.227.160.186:8080";
    private RequestSpecification requestSpecification;

    static {
        RestAssured.filters(new LoggingFilter());
    }
    public BaseService(){
        requestSpecification=given().baseUri(BASE_URL);
    }
    protected Response postRequest(Object payload, String endpoint){
        return requestSpecification.contentType(ContentType.JSON).body(payload).post(endpoint);
    }
    protected Response getRequest(String endpoint){
        return requestSpecification.get(endpoint);
    }
    protected void setAuthToken(String token){
        requestSpecification.contentType(ContentType.JSON).header("Authorization","Bearer "+ token);
    }
    protected Response putRequest(Object payload, String endpoint){
        return requestSpecification.body(payload).put(endpoint);
    }
}
