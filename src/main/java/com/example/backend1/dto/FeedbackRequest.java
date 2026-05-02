package com.example.backend1.dto;

import lombok.Data;

@Data
public class FeedbackRequest {
    private Long resourceId;
    private String message;
}
