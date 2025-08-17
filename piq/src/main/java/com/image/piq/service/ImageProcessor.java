package com.image.piq.service;

import org.springframework.web.multipart.MultipartFile;

public interface ImageProcessor {
    byte[] resizeImage(MultipartFile file, int width, int height) throws Exception;
    byte[] cropImage(MultipartFile file, int x, int y, int width, int height) throws Exception;
    byte[] grayscaleImage(MultipartFile file) throws Exception;
}
