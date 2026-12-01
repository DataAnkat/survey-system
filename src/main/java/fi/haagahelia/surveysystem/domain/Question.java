package fi.haagahelia.surveysystem.domain;

import org.hibernate.boot.internal.Extends;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;

@Entity
public class Question {
    @Id
    @GeneratedValue
    private Long id;

    private String question;

    @ManyToOne
    @JoinColumn(name = "survey_id")
    private Survey survey;

    QuestionType type;

    public Question() {

    }

    public Question(String question, Survey survey, QuestionType type) {
        this.question = question;
        this.survey = survey;
        this.type = type;
    }

    public String getQuestion() {
        return question;
    }

    public void setQuestion(String question) {
        this.question = question;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Survey getSurvey() {
        return survey;
    }

    public void setSurvey(Survey survey) {
        this.survey = survey;
    }

    public QuestionType getType() {
        return type;
    }

    public void setType(QuestionType type) {
        this.type = type;
    }
}

