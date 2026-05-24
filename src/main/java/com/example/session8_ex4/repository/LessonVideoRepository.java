package com.example.session8_ex4.repository;

import com.example.session8_ex4.entity.LessonVideo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface LessonVideoRepository extends JpaRepository<LessonVideo, Long> {
}
