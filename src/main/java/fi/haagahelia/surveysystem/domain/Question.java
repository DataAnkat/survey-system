package fi.haagahelia.surveysystem.domain;

import java.util.List;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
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

    @ElementCollection(fetch = FetchType.EAGER)
    private List<String> possibleAns;

    @ManyToOne
    @JoinColumn(name = "survey_id")
    private Survey survey;

    QuestionType type;

    public Question() {

    }

    public Question(String question, Survey survey, QuestionType type, List<String> ans) {
        this.question = question;
        this.survey = survey;
        this.type = type;
        this.possibleAns = ans;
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

    public List<String> getPossibleAns() {
        return possibleAns;
    }

    public void setPossibleAns(List<String> possibleAns) {
        this.possibleAns = possibleAns;
    }
}

