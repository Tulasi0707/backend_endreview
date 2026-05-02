package com.example.backend1.controller;

import com.example.backend1.dto.FeedbackRequest;
import com.example.backend1.model.Feedback;
import com.example.backend1.service.FeedbackService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/feedback")
@CrossOrigin(origins = "http://localhost:5173")
public class FeedbackController {

    @Autowired
    private FeedbackService feedbackService;

    @PostMapping
    public ResponseEntity<?> submitFeedback(@RequestBody FeedbackRequest request) {
        Feedback feedback = feedbackService.saveFeedback(request.getResourceId(), request.getMessage());
        return ResponseEntity.ok(Map.of(
                "message", "Feedback submitted successfully",
                "feedbackId", feedback.getId()
        ));
    }

    @GetMapping("/resource/{resourceId}")
    public ResponseEntity<List<Feedback>> getFeedbackByResource(@PathVariable Long resourceId) {
        List<Feedback> feedback = feedbackService.getFeedbackByResourceId(resourceId);
        return ResponseEntity.ok(feedback);
    }

    @GetMapping
    public ResponseEntity<List<Feedback>> getAllFeedback() {
        List<Feedback> feedback = feedbackService.getAllFeedback();
        return ResponseEntity.ok(feedback);
    }
}
