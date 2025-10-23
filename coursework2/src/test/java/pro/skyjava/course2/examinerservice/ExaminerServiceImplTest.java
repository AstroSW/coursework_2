package pro.skyjava.course2.examinerservice;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.web.server.ResponseStatusException;
import pro.skyjava.course2.examinerservice.domain.Question;
import pro.skyjava.course2.examinerservice.service.ExaminerServiceImpl;
import pro.skyjava.course2.examinerservice.service.QuestionService;

import java.util.HashSet;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class ExaminerServiceImplTest {
    @Mock
    private QuestionService questionService;

    @InjectMocks
    private ExaminerServiceImpl examinerService;

    @Test
    void getQuestions_ShouldReturnCorrectAmountOfQuestions() {
        int amount = 3;
        Set<Question> mockQuestions = createMockQuestions(5);

        when(questionService.getAllQuestions()).thenReturn(mockQuestions);
        when(questionService.getRandomQuestion())
                .thenReturn(new Question("Q1", "A1"))
                .thenReturn(new Question("Q2", "A2"))
                .thenReturn(new Question("Q3", "A3"));

        Set<Question> result = examinerService.getQuestions(amount);

        assertNotNull(result);
        assertEquals(amount, result.size());
        verify(questionService, times(amount)).getRandomQuestion();
        verify(questionService, times(1)).getAllQuestions();
    }

    @Test
    void getQuestions_ShouldThrowExceptionWhenAmountIsZero() {
        int amount = 0;

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> examinerService.getQuestions(amount));

        assertEquals("400 BAD_REQUEST \"Количество вопросов должно быть больше нуля\"",
                exception.getMessage());
        verify(questionService, never()).getRandomQuestion();
    }

    @Test
    void getQuestions_ShouldThrowExceptionWhenAmountIsNegative() {
        int amount = -5;

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> examinerService.getQuestions(amount));

        assertEquals("400 BAD_REQUEST \"Количество вопросов должно быть больше нуля\"",
                exception.getMessage());
        verify(questionService, never()).getRandomQuestion();
    }

    @Test
    void getQuestions_ShouldThrowExceptionWhenAmountExceedsTotalQuestions() {
        int amount = 10;
        Set<Question> mockQuestions = createMockQuestions(5);

        when(questionService.getAllQuestions()).thenReturn(mockQuestions);

        ResponseStatusException exception = assertThrows(ResponseStatusException.class,
                () -> examinerService.getQuestions(amount));

        assertEquals("400 BAD_REQUEST \"Количество запрошеных вопросов превышает их общее количество\"",
                exception.getMessage());
        verify(questionService, never()).getRandomQuestion();
    }

    @Test
    void getQuestions_ShouldHandleDuplicateQuestions() {
        int amount = 3;
        Set<Question> mockQuestions = createMockQuestions(5);
        Question duplicateQuestion = new Question("Q1", "A1");

        when(questionService.getAllQuestions()).thenReturn(mockQuestions);
        when(questionService.getRandomQuestion())
                .thenReturn(duplicateQuestion)
                .thenReturn(duplicateQuestion) // Дубликат
                .thenReturn(new Question("Q2", "A2"))
                .thenReturn(new Question("Q3", "A3"));

        Set<Question> result = examinerService.getQuestions(amount);

        assertNotNull(result);
        assertEquals(amount, result.size());
        verify(questionService, atLeast(amount)).getRandomQuestion();
    }

    @Test
    void getQuestions_ShouldReturnUniqueQuestions() {
        int amount = 3;
        Set<Question> mockQuestions = createMockQuestions(5);

        when(questionService.getAllQuestions()).thenReturn(mockQuestions);
        when(questionService.getRandomQuestion())
                .thenReturn(new Question("Q1", "A1"))
                .thenReturn(new Question("Q2", "A2"))
                .thenReturn(new Question("Q3", "A3"));

        Set<Question> result = examinerService.getQuestions(amount);

        assertNotNull(result);
        assertEquals(amount, result.size());

        Set<String> questionTexts = new HashSet<>();
        for (Question question : result) {
            assertTrue(questionTexts.add(question.getQuestion()));
        }
    }

    private Set<Question> createMockQuestions(int count) {
        Set<Question> questions = new HashSet<>();
        for (int i = 1; i <= count; i++) {
            questions.add(new Question("Q" + i, "A" + i));
        }
        return questions;
    }
}
