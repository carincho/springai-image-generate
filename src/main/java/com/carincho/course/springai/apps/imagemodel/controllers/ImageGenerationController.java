package com.carincho.course.springai.apps.imagemodel.controllers;

import com.carincho.course.springai.apps.imagemodel.services.ImageGenerationService;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ImageGenerationController {

    private final ImageGenerationService imageGenerationService;

    public ImageGenerationController(ImageGenerationService imageGenerationService) {
        this.imageGenerationService = imageGenerationService;
    }

    @GetMapping("/api/images/generate")
    public ResponseEntity<byte[]> generateImage(@RequestParam String prompt) {

        byte[]imageBytes = imageGenerationService.generateImage(prompt);
        return ResponseEntity.ok()
                .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=generate.png" )
                .contentType(MediaType.IMAGE_PNG)
                .body(imageBytes);
    }
}
