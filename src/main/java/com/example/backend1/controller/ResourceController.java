package com.example.backend1.controller;

import com.example.backend1.model.Resource;
import com.example.backend1.service.ResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.InputStreamResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType; // ✅ FIXED IMPORT
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/resources")
@CrossOrigin(origins = "http://localhost:5173")
public class ResourceController {

    @Autowired
    private ResourceService resourceService;

    // ✅ UPLOAD
    @PostMapping("/upload")
    public ResponseEntity<?> uploadResource(
            @RequestParam("title") String title,
            @RequestParam("category") String category,
            @RequestParam("description") String description,
            @RequestParam("file") MultipartFile file) {
        try {
            Resource savedResource = resourceService.saveResource(title, category, description, file);
            return ResponseEntity.ok(savedResource);
        } catch (IOException e) {
            return ResponseEntity.badRequest().body("File upload failed: " + e.getMessage());
        }
    }

    // ✅ GET ALL RESOURCES
    @GetMapping
    public ResponseEntity<List<Map<String, Object>>> getAllResources() {
        List<Resource> resources = resourceService.getAllResources();

        List<Map<String, Object>> response = resources.stream()
                .map(resource -> {
                    Map<String, Object> map = new java.util.HashMap<>();
                    map.put("id", resource.getId());
                    map.put("title", resource.getTitle());
                    map.put("category", resource.getCategory());
                    map.put("description", resource.getDescription());
                    map.put("fileName", resource.getFileName());
                    map.put("filePath", buildPublicFileUrl(resource.getFilePath()));
                    return map;
                })
                .collect(Collectors.toList());

        return ResponseEntity.ok(response);
    }

    // ✅ BUILD FILE URL
    private String buildPublicFileUrl(String filePath) {
        if (filePath == null || filePath.isEmpty()) {
            return "";
        }

        String normalized = filePath.replace("\\", "/");

        if (!normalized.startsWith("uploads/")) {
            normalized = "uploads/" + normalized;
        }

        return "http://localhost:8080/" + normalized;
    }

    // ✅ DOWNLOAD
    @GetMapping("/download/{id}")
    public ResponseEntity<?> downloadResource(@PathVariable Long id) {
        Resource resource = resourceService.getResourceById(id);

        if (resource == null) {
            return ResponseEntity.notFound().build();
        }

        try {
            Path filePath = Paths.get(resource.getFilePath());

            if (!Files.exists(filePath)) {
                return ResponseEntity.notFound().build();
            }

            InputStreamResource resourceStream =
                    new InputStreamResource(new FileInputStream(filePath.toFile()));

            HttpHeaders headers = new HttpHeaders();
            headers.add(HttpHeaders.CONTENT_DISPOSITION,
                    "attachment; filename=\"" + resource.getFileName() + "\"");

            return ResponseEntity.ok()
                    .headers(headers)
                    .contentLength(Files.size(filePath))
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .body(resourceStream);

        } catch (IOException e) {
            return ResponseEntity.internalServerError()
                    .body("Download failed: " + e.getMessage());
        }
    }
}