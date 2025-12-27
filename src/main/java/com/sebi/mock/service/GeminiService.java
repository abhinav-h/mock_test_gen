package com.sebi.mock.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class GeminiService {

    @Value("${gemini.api.key:}")
    private String apiKey;

    @Value("${gemini.api.url:}")
    private String apiUrl;

    public String generateQuestion(String topic, String difficulty) {
        // TODO: Implement Gemini API integration for question generation
        return "";
    }

    public String analyzeAnswer(String question, String userAnswer) {
        // TODO: Implement answer analysis using Gemini API
        return "";
    }

}
