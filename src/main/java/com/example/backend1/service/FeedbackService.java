package com.example.backend1.service;

import com.example.backend1.model.Feedback;
import com.example.backend1.repository.FeedbackRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FeedbackService {

    @Autowired
    private FeedbackRepository feedbackRepository;

    public Feedback saveFeedback(Long resourceId, String message) {
        if (message == null || message.trim().isEmpty()) {
            throw new RuntimeException("Message cannot be empty");
        }

        if (resourceId == null || resourceId <= 0) {
            throw new RuntimeException("Invalid resource ID");
        }

        Feedback feedback = new Feedback();
        feedback.setResourceId(resourceId);
        feedback.setMessage(message.trim());

        return feedbackRepository.save(feedback);
    }

    public List<Feedback> getFeedbackByResourceId(Long resourceId) {
        return feedbackRepository.findByResourceId(resourceId);
    }

    public List<Feedback> getAllFeedback() {
        return feedbackRepository.findAll();
    }

    public Feedback getFeedbackById(Long id) {
        return feedbackRepository.findById(id).orElse(null);
    }
}
