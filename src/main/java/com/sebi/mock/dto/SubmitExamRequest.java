package com.sebi.mock.dto;

import java.util.List;

public class SubmitExamRequest {

    private Long userId;
    private Long examPaperId;
    private List<AnswerDTO> answers;

    // Constructors
    public SubmitExamRequest() {
    }

    public SubmitExamRequest(Long userId, Long examPaperId, List<AnswerDTO> answers) {
        this.userId = userId;
        this.examPaperId = examPaperId;
        this.answers = answers;
    }

    // Getters and Setters
    public Long getUserId() {
        return userId;
    }

    public void setUserId(Long userId) {
        this.userId = userId;
    }

    public Long getExamPaperId() {
        return examPaperId;
    }

    public void setExamPaperId(Long examPaperId) {
        this.examPaperId = examPaperId;
    }

    public List<AnswerDTO> getAnswers() {
        return answers;
    }

    public void setAnswers(List<AnswerDTO> answers) {
        this.answers = answers;
    }

    // Inner class for answer details
    public static class AnswerDTO {
        private Long questionId;
        private String selectedAnswer;
        private Integer timeSpent;

        public AnswerDTO() {
        }

        public AnswerDTO(Long questionId, String selectedAnswer, Integer timeSpent) {
            this.questionId = questionId;
            this.selectedAnswer = selectedAnswer;
            this.timeSpent = timeSpent;
        }

        public Long getQuestionId() {
            return questionId;
        }

        public void setQuestionId(Long questionId) {
            this.questionId = questionId;
        }

        public String getSelectedAnswer() {
            return selectedAnswer;
        }

        public void setSelectedAnswer(String selectedAnswer) {
            this.selectedAnswer = selectedAnswer;
        }

        public Integer getTimeSpent() {
            return timeSpent;
        }

        public void setTimeSpent(Integer timeSpent) {
            this.timeSpent = timeSpent;
        }
    }

}
