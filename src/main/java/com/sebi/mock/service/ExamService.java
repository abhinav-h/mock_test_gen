package com.sebi.mock.service;

import com.sebi.mock.dto.ExamResultDTO;
import com.sebi.mock.dto.QuestionDTO;
import com.sebi.mock.dto.StartExamRequest;
import com.sebi.mock.dto.SubmitExamRequest;
import com.sebi.mock.entity.ExamPaper;
import com.sebi.mock.repository.ExamPaperRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ExamService {

    @Autowired
    private ExamPaperRepository examPaperRepository;

    @Autowired
    private QuestionService questionService;

    public List<QuestionDTO> startExam(StartExamRequest request) {
        // TODO: Implement exam start logic
        return questionService.generateQuestions(request);
    }

    public ExamResultDTO submitExam(SubmitExamRequest request) {
        // TODO: Implement exam submission and scoring logic
        ExamResultDTO result = new ExamResultDTO();
        return result;
    }

}
