package com.example.session8_ex4.controller;

import com.example.session8_ex4.service.LessonService;
import jakarta.validation.constraints.Min;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import java.util.LinkedHashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/lessons")
@Validated
public class LessonController {

    private final LessonService lessonService;

    public LessonController(LessonService lessonService) {
        this.lessonService = lessonService;
    }

    @GetMapping("/watch")
    public ResponseEntity<?> watchLesson(
            @RequestHeader("X-User") String username,
            @RequestParam @Min(value = 1, message = "lessonId must be greater than or equal to 1") Long lessonId) {

        String videoUrl = lessonService.watchLesson(lessonId, username);

        Map<String, Object> response = new LinkedHashMap<>();
        response.put("lessonId", lessonId);
        response.put("videoUrl", videoUrl);
        response.put("message", "Video is ready to play.");

        return ResponseEntity.ok(response);
    }
}
