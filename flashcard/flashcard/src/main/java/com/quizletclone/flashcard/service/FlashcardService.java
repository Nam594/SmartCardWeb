package com.quizletclone.flashcard.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.quizletclone.flashcard.model.Flashcard;
import com.quizletclone.flashcard.model.QuizQuestion;
import com.quizletclone.flashcard.model.QuizQuestionResult;
import com.quizletclone.flashcard.repository.FlashcardRepository;
import com.quizletclone.flashcard.repository.QuizQuestionRepository;
import com.quizletclone.flashcard.repository.QuizQuestionResultRepository;

@Service
public class FlashcardService {
    @Autowired
    private FlashcardRepository flashcardRepository;
    
    @Autowired
    private QuizQuestionRepository quizQuestionRepository;
    
    @Autowired
    private QuizQuestionResultRepository quizQuestionResultRepository;

    public List<Flashcard> getAllFlashcards() {
        return flashcardRepository.findAll();
    }

    public Optional<Flashcard> getFlashcardById(Integer id) {
        return flashcardRepository.findById(id);
    }

    public List<Flashcard> getFlashcardsByDeckId(Integer deckId) {
        return flashcardRepository.findByDeckId(deckId);
    }

    public long getFlashcardCountByDeckId(Integer deckId) {
        return flashcardRepository.countByDeckId(deckId);
    }

    public Flashcard saveFlashcard(Flashcard flashcard) {
        return flashcardRepository.save(flashcard);
    }

    @Transactional
    public void deleteFlashcard(Integer id) {
        // Lấy tất cả quiz questions liên quan đến flashcard này
        List<QuizQuestion> quizQuestions = quizQuestionRepository.findByFlashcard_Id(id);
        
        // Xóa tất cả quiz question results trước
        for (QuizQuestion quizQuestion : quizQuestions) {
            List<QuizQuestionResult> results = quizQuestionResultRepository.findByQuizQuestion(quizQuestion);
            quizQuestionResultRepository.deleteAll(results);
        }
        
        // Sau đó xóa quiz questions
        quizQuestionRepository.deleteAll(quizQuestions);
        
        // Cuối cùng xóa flashcard
        flashcardRepository.deleteById(id);
    }

    public int countFlashcardsByMonthAndYear(int month, int year) {
        return flashcardRepository.countFlashcardsByMonthAndYear(month, year);
    }
}