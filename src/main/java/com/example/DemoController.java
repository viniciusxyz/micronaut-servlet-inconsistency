package com.example;

import io.micronaut.context.annotation.Parameter;
import io.micronaut.http.annotation.Controller;
import io.micronaut.http.annotation.Part;
import io.micronaut.http.annotation.Post;
import io.micronaut.http.annotation.QueryValue;

@Controller("/demo")
public class DemoController {

    @Post(value = "/form-part", produces = {"application/json"}, consumes = {"application/x-www-form-urlencoded"})
    public String indexPart(@Part("grant_type") String grantType, @Part("client_id") String clientId) {
        return String.format("Grant Type: %s - Client Id %s", grantType, clientId);
    }

    @Post(value = "/form-query", produces = {"application/json"}, consumes = {"application/x-www-form-urlencoded"})
    public String indexQuery(@QueryValue("grant_type") String grantType, @QueryValue("client_id") String clientId) {
        return String.format("Grant Type: %s - Client Id %s", grantType, clientId);
    }

    @Post(value = "/form-parameter", produces = {"application/json"}, consumes = {"application/x-www-form-urlencoded"})
    public String indexParameter(@Parameter("grant_type") String grantType, @Parameter("client_id") String clientId) {
        return String.format("Grant Type: %s - Client Id %s", grantType, clientId);
    }
}