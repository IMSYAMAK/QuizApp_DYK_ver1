package org.syamak.quizproject.model;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Questions {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String category;
    private String question;
    private String difficulty;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    private String correct_answer;
}




































