package com.example.demo.service;

import com.example.demo.entity.Lesson;
import com.example.demo.entity.StudyHistory;
import com.example.demo.repository.LessonRepository;
import com.example.demo.repository.StudyHistoryRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class StudyService {
    private final LessonRepository lessonRepository;
    private final StudyHistoryRepository studyHistoryRepository;

    public StudyService(LessonRepository lessonRepository, StudyHistoryRepository studyHistoryRepository) {
        this.lessonRepository = lessonRepository;
        this.studyHistoryRepository = studyHistoryRepository;
    }

    public List<Lesson> getAllLessons() {
        return lessonRepository.findAll();
    }

    public Optional<Lesson> getLessonById(Long id) {
        return lessonRepository.findById(id);
    }

    @Transactional
    public void completeLesson(Long lessonId) {
        Lesson lesson = lessonRepository.findById(lessonId)
                .orElseThrow(() -> new IllegalArgumentException("Invalid lesson ID: " + lessonId));
        
        StudyHistory history = new StudyHistory();
        history.setLesson(lesson);
        history.setCompletedAt(LocalDateTime.now());
        studyHistoryRepository.save(history);
    }

    public List<StudyHistory> getStudyHistory() {
        return studyHistoryRepository.findAllByOrderByCompletedAtDesc();
    }
}
