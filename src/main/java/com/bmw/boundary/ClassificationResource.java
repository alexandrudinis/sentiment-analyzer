package com.bmw.boundary;

import com.bmw.control.HuggingFaceClassifier;
import com.bmw.entity.HuggingFaceClassificationRequest;
import com.bmw.entity.HuggingFaceClassification;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.logging.Level;
import java.util.logging.Logger;

@Path("/api")
@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
public class ClassificationResource {

    private static final Logger LOGGER = Logger.getLogger(ClassificationResource.class.getName());

    @Inject
    HuggingFaceClassifier clf;

    @POST
    @Path("/classify")
    public Response classify(HuggingFaceClassificationRequest req){
        LOGGER.info("Received classification request: " + req);
        try {
            HuggingFaceClassification out = clf.classify(req);
            LOGGER.info("Classification successful: " + out);
            return Response.ok(out).build();
        } catch (Exception e){
            LOGGER.log(Level.SEVERE, "Classification failed", e);
            return Response.status(500).build();
        }
    }
}
