package com.image.piq.service;

import net.coobird.thumbnailator.Thumbnails;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.image.BufferedImage;
import java.io.ByteArrayOutputStream;

@Service
public class ImageProcessorImpl implements ImageProcessor {

    @Override
    public byte[] resizeImage(MultipartFile file, int width, int height) throws Exception {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        Thumbnails.of(file.getInputStream())
                .size(width, height)
                .outputFormat("jpg") // always return jpg
                .toOutputStream(baos);
        return baos.toByteArray();
    }

    @Override
    public byte[] cropImage(MultipartFile file, int x, int y, int width, int height) throws Exception {
        BufferedImage originalImage = ImageIO.read(file.getInputStream());

        // ✅ Ensure crop dimensions are within image bounds
        int cropWidth = Math.min(width, originalImage.getWidth() - x);
        int cropHeight = Math.min(height, originalImage.getHeight() - y);

        if (cropWidth <= 0 || cropHeight <= 0) {
            throw new IllegalArgumentException("Invalid crop dimensions");
        }

        BufferedImage cropped = originalImage.getSubimage(x, y, cropWidth, cropHeight);

        // ✅ Preserve PNG transparency if original was PNG
        String format = "png";
        if (!"image/png".equalsIgnoreCase(file.getContentType())) {
            format = "jpg"; // fallback for jpeg
        }

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(cropped, format, baos);
        return baos.toByteArray();
    }


    @Override
    public byte[] grayscaleImage(MultipartFile file) throws Exception {
        BufferedImage originalImage = ImageIO.read(file.getInputStream());
        BufferedImage gray = new BufferedImage(originalImage.getWidth(), originalImage.getHeight(), BufferedImage.TYPE_BYTE_GRAY);
        gray.getGraphics().drawImage(originalImage, 0, 0, null);

        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        ImageIO.write(gray, "jpg", baos);
        return baos.toByteArray();
    }
}
