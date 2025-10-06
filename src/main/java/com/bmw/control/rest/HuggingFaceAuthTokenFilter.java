package com.bmw.control.rest;

import jakarta.inject.Singleton;
import jakarta.ws.rs.client.ClientRequestContext;
import jakarta.ws.rs.client.ClientRequestFilter;
import jakarta.ws.rs.ext.Provider;
import org.eclipse.microprofile.config.inject.ConfigProperty;

@Singleton
@Provider
public class HuggingFaceAuthTokenFilter implements ClientRequestFilter {
    @ConfigProperty(name = "hf.token")
    String authToken;

    @Override
    public void filter(ClientRequestContext requestContext) {
        requestContext.getHeaders().add("Authorization", "Bearer " + authToken);
    }
}
