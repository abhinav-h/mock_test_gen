package com.sebi.mock.service;

import com.sebi.mock.dto.QuestionDTO;
import com.sebi.mock.dto.StartExamRequest;
import com.sebi.mock.entity.QuestionBank;
import com.sebi.mock.repository.QuestionBankRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionService {

    @Autowired
    private QuestionBankRepository questionBankRepository;

    @Autowired
    private GeminiService geminiService;

    public List<QuestionDTO> generateQuestions(StartExamRequest request) {
        // TODO: Implement question generation logic
        return List.of();
    }

    public QuestionBank saveQuestion(QuestionBank question) {
        return questionBankRepository.save(question);
    }

}
