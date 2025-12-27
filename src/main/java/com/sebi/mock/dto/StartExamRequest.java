package com.sebi.mock.dto;

public class StartExamRequest {

    private Long userId;
    private String examType;
    private Integer numberOfQuestions;
    private String difficulty;
    private String topic;

    // Constructors
    public StartExamRequest() {
    }

    public StartExamRequest(Long userId, String examType, Integer numberOfQuestions, String difficulty, String topic) {
        this.userId = userId;
        this.examType = examType;
        this.numberOfQuestions = numberOfQuestions;
        this.difficulty = difficulty;
        this.topic = topic;
    }

    // Getters and Setters
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public String getExamType() {
        return examType;
    }

    public void setExamType(String examType) {
        this.examType = examType;
    }

    public Integer getNumberOfQuestions() {
        return numberOfQuestions;
    }

    public void setNumberOfQuestions(Integer numberOfQuestions) {
        this.numberOfQuestions = numberOfQuestions;
    }

    public String getDifficulty() {
        return difficulty;
    }

    public void setDifficulty(String difficulty) {
        this.difficulty = difficulty;
    }

    public String getTopic() {
        return topic;
    }

    public void setTopic(String topic) {
        this.topic = topic;
    }

}
