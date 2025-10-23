package pro.skyjava.course2.examinerservice.service;

import pro.skyjava.course2.examinerservice.domain.Question;

import java.util.Collection;

public interface QuestionService {

    String addQuestion(String q, String a);

    String removeQuestion(String q, String a);

    Collection<Question> getAllQuestions();

    Question getRandomQuestion();
}