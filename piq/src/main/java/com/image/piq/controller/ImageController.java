package com.image.piq.controller;

import com.image.piq.service.ImageProcessor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/image")
public class ImageController {

    private static final Logger logger = LoggerFactory.getLogger(ImageController.class);

    @Autowired
    private ImageProcessor processor;

    @PostMapping("/resize")
    public ResponseEntity<byte[]> resizeImage(@RequestParam("file") MultipartFile file,
                                              @RequestParam("width") Integer width,
                                              @RequestParam("height") Integer height) {
        try {
            logger.info("Received /resize request: file={}, width={}, height={}",
                    file != null ? file.getOriginalFilename() : "null",
                    width, height);

            if (file == null || file.isEmpty()) {
                logger.error("File is missing or empty!");
                return ResponseEntity.badRequest().body(null);
            }
            if (width == null || height == null) {
                logger.error("Width or height missing! width={}, height={}", width, height);
                return ResponseEntity.badRequest().body(null);
            }

            byte[] resized = processor.resizeImage(file, width, height);

            logger.info("Resize successful, returning {} bytes", resized.length);

            return ResponseEntity.ok()
                    .header(HttpHeaders.CONTENT_DISPOSITION, "inline; filename=output.jpg")
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(resized);

        } catch (Exception e) {
            logger.error("Error during resize", e);
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping("/crop")
    public ResponseEntity<byte[]> cropImage(@RequestParam("file") MultipartFile file,
                                            @RequestParam("x") Integer x,
                                            @RequestParam("y") Integer y,
                                            @RequestParam("width") Integer width,
                                            @RequestParam("height") Integer height) {
        try {
            logger.info("Received /crop request: file={}, x={}, y={}, width={}, height={}",
                    file != null ? file.getOriginalFilename() : "null",
                    x, y, width, height);

            if (file == null || file.isEmpty()) {
                logger.error("File is missing or empty!");
                return ResponseEntity.badRequest().body(null);
            }

            byte[] cropped = processor.cropImage(file, x, y, width, height);
            logger.info("Crop successful, returning {} bytes", cropped.length);

            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(cropped);

        } catch (Exception e) {
            logger.error("Error during crop", e);
            return ResponseEntity.status(500).build();
        }
    }

    @PostMapping("/grayscale")
    public ResponseEntity<byte[]> grayscaleImage(@RequestParam("file") MultipartFile file) {
        try {
            logger.info("Received /grayscale request: file={}",
                    file != null ? file.getOriginalFilename() : "null");

            if (file == null || file.isEmpty()) {
                logger.error("File is missing or empty!");
                return ResponseEntity.badRequest().body(null);
            }

            byte[] gray = processor.grayscaleImage(file);
            logger.info("Grayscale successful, returning {} bytes", gray.length);

            return ResponseEntity.ok()
                    .contentType(MediaType.IMAGE_JPEG)
                    .body(gray);

        } catch (Exception e) {
            logger.error("Error during grayscale", e);
            return ResponseEntity.status(500).build();
        }
    }
}