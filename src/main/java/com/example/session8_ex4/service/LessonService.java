package com.example.session8_ex4.service;

import com.example.session8_ex4.entity.LessonVideo;
import com.example.session8_ex4.exception.AccessDeniedException;
import com.example.session8_ex4.exception.ResourceNotFoundException;
import com.example.session8_ex4.repository.LessonVideoRepository;
import org.springframework.stereotype.Service;

import java.util.Arrays;
import java.util.List;

@Service
public class LessonService {

    private final LessonVideoRepository lessonVideoRepository;

    // Danh sách giả lập các courseId mà user đã mua
    // Trong thực tế sẽ truy vấn từ bảng Enrollment/Purchase
    private static final List<Long> PURCHASED_COURSE_IDS = Arrays.asList(1L);

    public LessonService(LessonVideoRepository lessonVideoRepository) {
        this.lessonVideoRepository = lessonVideoRepository;
    }

    public String watchLesson(Long lessonId, String username) {
        // Bước 1: Kiểm tra video có tồn tại không
        LessonVideo video = lessonVideoRepository.findById(lessonId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Lesson video with ID " + lessonId + " not found."));

        // Bước 2: Nếu video không miễn phí, kiểm tra user đã mua khóa học chưa
        if (!video.getIsFree()) {
            if (!PURCHASED_COURSE_IDS.contains(video.getCourseId())) {
                throw new AccessDeniedException(
                        "You have not purchased this course yet.");
            }
        }

        // Trả về link video
        return video.getVideoUrl();
    }
}
