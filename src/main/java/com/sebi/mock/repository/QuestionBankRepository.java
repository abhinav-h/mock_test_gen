package com.sebi.mock.repository;

import com.sebi.mock.entity.QuestionBank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionBankRepository extends JpaRepository<QuestionBank, Long> {

    List<QuestionBank> findByTopic(String topic);

    List<QuestionBank> findByDifficulty(String difficulty);

}
