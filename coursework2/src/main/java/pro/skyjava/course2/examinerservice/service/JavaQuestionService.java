package pro.skyjava.course2.examinerservice.service;

import org.springframework.stereotype.Service;
import pro.skyjava.course2.examinerservice.domain.Question;

import java.util.*;

@Service
public class JavaQuestionService implements QuestionService {
    private final Set<Question> questions;

    public JavaQuestionService() {
        questions = new HashSet<>();
        isQuestions();
    }

    @Override
    public String addQuestion(String q, String a) {
        Boolean add = questions.add(new Question(q, a));
        return add ? "Вопрос успешно добавлен"
                : "Такой вопрос уже существует";
    }

    @Override
    public String removeQuestion(String q, String a) {
        Boolean remove = questions.remove(new Question(q, a));
        return remove ? "Вопрос успешно удален"
                : "Такого вопроса нет в списке";
    }

    @Override
    public Set<Question> getAllQuestions() {
        return Collections.unmodifiableSet(questions);
    }

    @Override
    public Question getRandomQuestion() {
        Random random = new Random();
        List<Question> questions = new ArrayList<>(getAllQuestions());
        int index = random.nextInt(questions.size());
        return questions.get(index);
    }

    public void isQuestions() {
        addQuestion("Что такое JVM?", "JVM (Java Virtual Machine) - это виртуальная машина, которая выполняет байт-код Java. Она обеспечивает кроссплатформенность приложений.");
        addQuestion("Что такое наследование в Java?", "Наследование - это механизм, при котором один класс может наследовать поля и методы другого класса. Ключевое слово extends.");
        addQuestion("Чем отличается ArrayList от LinkedList?", "ArrayList основан на массиве, быстрый доступ по индексу. LinkedList основан на двусвязном списке, быстрая вставка и удаление элементов.");
        addQuestion("Какие виды исключений есть в Java?", "Checked (проверяемые - должны обрабатываться), Unchecked (непроверяемые - RuntimeException) и Error (ошибки виртуальной машины).");
        addQuestion("Что такое synchronized в Java?", "Ключевое слово synchronized используется для синхронизации потоков и предотвращения состояния гонки (race condition).");
        addQuestion("Что такое лямбда-выражения?", "Лямбда-выражения - это анонимные функции, которые позволяют писать более компактный код и используются в функциональном программировании.");
        addQuestion("Что такое Garbage Collector в Java?", "Garbage Collector - это механизм автоматического управления памятью, который освобождает память от неиспользуемых объектов.");
        addQuestion("Что такое функциональный интерфейс?", "Функциональный интерфейс - это интерфейс с одним абстрактным методом. Аннотируется @FunctionalInterface.");
        addQuestion("Для чего используются Stream API?", "Stream API используется для обработки коллекций данных в функциональном стиле с операциями filter, map, reduce и другими.");
        addQuestion("Что такое аннотации в Java?", "Аннотации - это метаданные, которые добавляют информацию к классам, методам или полям. Примеры: @Override, @Deprecated.");
    }
}