package com.bmw.control;

import com.bmw.control.rest.HuggingFaceRestClient;
import com.bmw.entity.HuggingFaceClassificationResponse;
import com.bmw.entity.HuggingFaceClassificationRequest;
import com.bmw.entity.HuggingFaceClassification;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import static org.junit.jupiter.api.Assertions.*;

class HuggingFaceClassifierTest {

    static class DummyRestClient implements HuggingFaceRestClient {
        HuggingFaceClassificationResponse response;
        boolean throwException = false;

        @Override
        public HuggingFaceClassificationResponse classify(String model, HuggingFaceClassificationRequest request) {
            if (throwException) throw new RuntimeException("error");
            return response;
        }
    }

    @Test
    void classify_returnsClassificationUnit() {
        HuggingFaceClassificationResponse mockResponse = Mockito.mock(HuggingFaceClassificationResponse.class);
        HuggingFaceClassification expected = new HuggingFaceClassification("POSITIVE", 0.9);
        Mockito.when(mockResponse.getClassification()).thenReturn(expected);

        DummyRestClient dummy = new DummyRestClient();
        dummy.response = mockResponse;

        HuggingFaceClassifier classifier = new HuggingFaceClassifier();
        classifier.modelName = "test-model";
        classifier.restClient = dummy;

        HuggingFaceClassification result = classifier.classify(new HuggingFaceClassificationRequest("I'm feeling good"));

        assertEquals(expected, result);
    }

    @Test
    void classify_returnsUnknownOnException() {
        DummyRestClient dummy = new DummyRestClient();
        dummy.throwException = true;

        HuggingFaceClassifier classifier = new HuggingFaceClassifier();
        classifier.modelName = "test-model";
        classifier.restClient = dummy;

        HuggingFaceClassification result = classifier.classify(new HuggingFaceClassificationRequest("Something is wrong"));

        assertEquals(HuggingFaceClassification.UNKNOWN, result);
    }
}