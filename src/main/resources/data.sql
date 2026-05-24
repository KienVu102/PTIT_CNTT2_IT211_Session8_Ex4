-- Course data
INSERT INTO courses (id, title) VALUES (1, 'Spring Boot Masterclass');
INSERT INTO courses (id, title) VALUES (2, 'React for Beginners');

-- LessonVideo data
INSERT INTO lesson_videos (id, course_id, video_url, is_free) VALUES (101, 1, 'https://cdn.elearning.com/videos/spring-intro.mp4', true);
INSERT INTO lesson_videos (id, course_id, video_url, is_free) VALUES (102, 1, 'https://cdn.elearning.com/videos/spring-di.mp4', false);
INSERT INTO lesson_videos (id, course_id, video_url, is_free) VALUES (103, 2, 'https://cdn.elearning.com/videos/react-hooks.mp4', false);
INSERT INTO lesson_videos (id, course_id, video_url, is_free) VALUES (105, 2, 'https://cdn.elearning.com/videos/react-state.mp4', false);
