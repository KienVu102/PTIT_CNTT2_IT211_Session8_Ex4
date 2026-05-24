package com.example.session8_ex4.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "lesson_videos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class LessonVideo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "course_id")
    private Long courseId;

    @Column(name = "video_url")
    private String videoUrl;

    @Column(name = "is_free")
    private Boolean isFree;
}
