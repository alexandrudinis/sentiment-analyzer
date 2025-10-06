package com.bmw.control.rest;

import com.bmw.entity.HuggingFaceClassificationRequest;
import com.bmw.entity.HuggingFaceClassificationResponse;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.annotation.RegisterProvider;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

@RegisterRestClient(configKey = "hf-rest-client")
@RegisterProvider(HuggingFaceAuthTokenFilter.class)
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public interface HuggingFaceRestClient {
    @POST
    @Path("/models/{modelName}")
    HuggingFaceClassificationResponse classify(
            @PathParam("modelName") String modelName,
            HuggingFaceClassificationRequest body
    );
}