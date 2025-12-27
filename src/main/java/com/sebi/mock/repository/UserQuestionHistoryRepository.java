package com.sebi.mock.repository;

import com.sebi.mock.entity.UserQuestionHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface UserQuestionHistoryRepository extends JpaRepository<UserQuestionHistory, Long> {

    List<UserQuestionHistory> findByUserId(Long userId);

    List<UserQuestionHistory> findByUserIdAndQuestionId(Long userId, Long questionId);

}
