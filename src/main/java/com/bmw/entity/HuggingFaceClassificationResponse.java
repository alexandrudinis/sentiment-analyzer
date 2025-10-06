package com.bmw.entity;

import java.util.List;

public class HuggingFaceClassificationResponse extends java.util.ArrayList<List<HuggingFaceClassification>> {
    public HuggingFaceClassification getClassification() {
        if (this.isEmpty()) {
            return HuggingFaceClassification.UNKNOWN;
        }

        List<HuggingFaceClassification> emotions = this.get(0);
        if (emotions.isEmpty()) {
            return HuggingFaceClassification.UNKNOWN;
        }

        return emotions.getFirst();
    }
}
