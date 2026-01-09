package com.quizletclone.flashcard.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.quizletclone.flashcard.model.QuizQuestion;
import com.quizletclone.flashcard.model.QuizQuestionResult;
import com.quizletclone.flashcard.repository.QuizQuestionRepository;
import com.quizletclone.flashcard.repository.QuizQuestionResultRepository;

@Service
public class QuizQuestionService {
    @Autowired
    private QuizQuestionRepository quizQuestionRepository;
    
    @Autowired
    private QuizQuestionResultRepository quizQuestionResultRepository;

    public List<QuizQuestion> getAllQuizQuestions() {
        return quizQuestionRepository.findAll();
    }

    public Optional<QuizQuestion> getQuizQuestionById(Integer id) {
        return quizQuestionRepository.findById(id);
    }

    public QuizQuestion saveQuizQuestion(QuizQuestion quizQuestion) {
        return quizQuestionRepository.save(quizQuestion);
    }

    @Transactional
    public void deleteQuizQuestion(Integer id) {
        // Xóa tất cả quiz question results liên quan trước
        Optional<QuizQuestion> optionalQuestion = quizQuestionRepository.findById(id);
        if (optionalQuestion.isPresent()) {
            QuizQuestion quizQuestion = optionalQuestion.get();
            List<QuizQuestionResult> results = quizQuestionResultRepository.findByQuizQuestion(quizQuestion);
            quizQuestionResultRepository.deleteAll(results);
        }
        // Sau đó xóa quiz question
        quizQuestionRepository.deleteById(id);
    }

    public List<QuizQuestion> getQuestionsByDeckId(Integer deckId) {
        return quizQuestionRepository.findByFlashcard_Deck_Id(deckId);
    }

    public Optional<QuizQuestion> getQuestionById(Integer id) {
        return quizQuestionRepository.findById(id);
    }

    public int countByDeckId(Integer deckId) {
        return quizQuestionRepository.countByFlashcard_Deck_Id(deckId);
    }

    public QuizQuestion updateQuestion(Integer id, QuizQuestion updatedQuestion) {
        return quizQuestionRepository.findById(id).map(question -> {
            question.setFlashcard(updatedQuestion.getFlashcard());
            question.setQuestionText(updatedQuestion.getQuestionText());
            question.setCorrectAnswer(updatedQuestion.getCorrectAnswer());
            return quizQuestionRepository.save(question);
        }).orElse(null);
    }

    public void deleteQuestion(Integer id) {
        deleteQuizQuestion(id);
    }
}