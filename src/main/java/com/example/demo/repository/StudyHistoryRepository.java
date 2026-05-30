package com.example.demo.repository;

import com.example.demo.entity.StudyHistory;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface StudyHistoryRepository extends JpaRepository<StudyHistory, Long> {
    List<StudyHistory> findAllByOrderByCompletedAtDesc();
}
