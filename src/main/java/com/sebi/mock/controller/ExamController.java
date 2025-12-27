package com.sebi.mock.controller;

import com.sebi.mock.dto.ExamResultDTO;
import com.sebi.mock.dto.QuestionDTO;
import com.sebi.mock.dto.StartExamRequest;
import com.sebi.mock.dto.SubmitExamRequest;
import com.sebi.mock.service.ExamService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/exam")
public class ExamController {

    @Autowired
    private ExamService examService;

    @PostMapping("/start")
    public ResponseEntity<List<QuestionDTO>> startExam(@RequestBody StartExamRequest request) {
        List<QuestionDTO> questions = examService.startExam(request);
        return ResponseEntity.ok(questions);
    }

    @PostMapping("/submit")
    public ResponseEntity<ExamResultDTO> submitExam(@RequestBody SubmitExamRequest request) {
        ExamResultDTO result = examService.submitExam(request);
        return ResponseEntity.ok(result);
    }

}
