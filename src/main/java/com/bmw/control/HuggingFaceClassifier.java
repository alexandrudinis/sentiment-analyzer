package com.bmw.control;

import com.bmw.control.rest.HuggingFaceRestClient;
import com.bmw.entity.HuggingFaceClassificationRequest;
import com.bmw.entity.HuggingFaceClassification;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.util.logging.Level;
import java.util.logging.Logger;


@ApplicationScoped
public class HuggingFaceClassifier {

    private static final Logger LOGGER = Logger.getLogger(HuggingFaceClassifier.class.getName());


    @ConfigProperty(name = "hf.model")
    String modelName;

    @RestClient
    HuggingFaceRestClient restClient;

    public HuggingFaceClassification classify(HuggingFaceClassificationRequest request) {
        LOGGER.info("Classifying request: " + request);
        try {
            HuggingFaceClassification result = restClient.classify(modelName, request).getClassification();
            LOGGER.info("Classification result: " + result);
            return result;
        } catch (Exception ex) {
            LOGGER.log(Level.SEVERE, "Classification failed", ex);
            return HuggingFaceClassification.UNKNOWN;
        }
    }
}