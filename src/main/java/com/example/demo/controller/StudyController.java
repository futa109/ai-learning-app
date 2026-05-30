package com.example.demo.controller;

import com.example.demo.entity.Lesson;
import com.example.demo.service.StudyService;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class StudyController {
    private final StudyService studyService;

    public StudyController(StudyService studyService) {
        this.studyService = studyService;
    }

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("lessons", studyService.getAllLessons());
        return "lessons/index";
    }

    @GetMapping("/lessons/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Lesson lesson = studyService.getLessonById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid lesson ID: " + id));
        model.addAttribute("lesson", lesson);
        return "lessons/detail";
    }

    @PostMapping("/lessons/{id}/complete")
    public String complete(@PathVariable Long id) {
        studyService.completeLesson(id);
        return "redirect:/history";
    }

    @GetMapping("/history")
    public String history(Model model) {
        model.addAttribute("history", studyService.getStudyHistory());
        return "history/index";
    }
}
