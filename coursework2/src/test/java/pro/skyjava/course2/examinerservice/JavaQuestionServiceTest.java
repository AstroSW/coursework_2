package pro.skyjava.course2.examinerservice;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import pro.skyjava.course2.examinerservice.domain.Question;
import pro.skyjava.course2.examinerservice.service.JavaQuestionService;

import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class JavaQuestionServiceTest {
    private JavaQuestionService javaQuestionService;

    @BeforeEach
    void setUp() {
        javaQuestionService = new JavaQuestionService();
    }

    @Test
    void addQuestion_ShouldAddNewQuestion() {
        String question = "Новый вопрос";
        String answer = "Новый ответ";

        String result = javaQuestionService.addQuestion(question, answer);

        assertEquals("Вопрос успешно добавлен", result);
        assertTrue(javaQuestionService.getAllQuestions().stream()
                .anyMatch(q -> q.getQuestion().equals(question) && q.getAnswer().equals(answer)));
    }

    @Test
    void addQuestion_ShouldReturnMessageWhenQuestionAlreadyExists() {
        String question = "Что такое JVM?";
        String answer = "JVM (Java Virtual Machine) - это виртуальная машина, которая выполняет байт-код Java. Она обеспечивает кроссплатформенность приложений.";

        String result = javaQuestionService.addQuestion(question, answer);

        assertEquals("Такой вопрос уже существует", result);
    }

    @Test
    void removeQuestion_ShouldRemoveExistingQuestion() {
        String question = "Что такое JVM?";
        String answer = "JVM (Java Virtual Machine) - это виртуальная машина, которая выполняет байт-код Java. Она обеспечивает кроссплатформенность приложений.";

        String result = javaQuestionService.removeQuestion(question, answer);

        assertEquals("Вопрос успешно удален", result);
        assertFalse(javaQuestionService.getAllQuestions().stream()
                .anyMatch(q -> q.getQuestion().equals(question)));
    }

    @Test
    void removeQuestion_ShouldReturnMessageWhenQuestionNotFound() {
        String question = "Несуществующий вопрос";
        String answer = "Несуществующий ответ";

        String result = javaQuestionService.removeQuestion(question, answer);

        assertEquals("Такого вопроса нет в списке", result);
    }

    @Test
    void getAllQuestions_ShouldReturnUnmodifiableSet() {
        Set<Question> questions = javaQuestionService.getAllQuestions();

        assertNotNull(questions);
        assertFalse(questions.isEmpty());

        assertThrows(UnsupportedOperationException.class, () -> questions.add(
                new Question("Тестовый вопрос", "Тестовый ответ")));
    }

    @Test
    void getRandomQuestion_ShouldReturnRandomQuestion() {
        Question randomQuestion1 = javaQuestionService.getRandomQuestion();
        Question randomQuestion2 = javaQuestionService.getRandomQuestion();

        assertNotNull(randomQuestion1);
        assertNotNull(randomQuestion2);
        assertTrue(javaQuestionService.getAllQuestions().contains(randomQuestion1));
        assertTrue(javaQuestionService.getAllQuestions().contains(randomQuestion2));
    }

    @Test
    void getRandomQuestion_ShouldReturnValidQuestionWithContent() {
        Question randomQuestion = javaQuestionService.getRandomQuestion();

        assertNotNull(randomQuestion);
        assertNotNull(randomQuestion.getQuestion());
        assertFalse(randomQuestion.getQuestion().isBlank());
        assertNotNull(randomQuestion.getAnswer());
        assertFalse(randomQuestion.getAnswer().isBlank());
    }

    @Test
    void isQuestions_ShouldInitializeWithDefaultQuestions() {
        Set<Question> questions = javaQuestionService.getAllQuestions();

        assertFalse(questions.isEmpty());
        assertTrue(questions.size() >= 10); // Проверяем, что добавились как минимум 10 вопросов
    }
}
