package org.syamak.quizproject.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.syamak.quizproject.model.Quiz;

public interface QuizDao  extends JpaRepository<Quiz,Integer> {
}
