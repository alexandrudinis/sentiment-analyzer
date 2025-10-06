package com.bmw.entity;

public record HuggingFaceClassification(String label, double score) {
    public static final HuggingFaceClassification UNKNOWN = new HuggingFaceClassification("UNKNOWN", 0.0);
}
