package com.image.piq.service;

import org.junit.jupiter.api.Test;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;

import static java.awt.image.BufferedImage.TYPE_BYTE_GRAY;
import static org.junit.jupiter.api.Assertions.*;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class ImageProcessorImplTest {

    @Test
    void testResizeImageMatchesTargetDimensions() throws Exception {
        String imageId = "photo1";
        int targetWidth = 400;
        int targetHeight = 150;


        ImageProcessorImpl processor = new ImageProcessorImpl();
        File resizedFile = processor.resizeImage(imageId, targetWidth, targetHeight);


        BufferedImage resizedImage = ImageIO.read(resizedFile);
        assertNotNull(resizedImage);
        assertEquals(targetWidth, resizedImage.getWidth());
        assertEquals(targetHeight, resizedImage.getHeight());
    }

    @Test
    void testResizeImageMatchesTargetDimensions1() throws Exception {
        String imageId = "photo1";
        int targetWidth = 1500;
        int targetHeight = 150;


        ImageProcessorImpl processor1 = new ImageProcessorImpl();
        File resizedFile = processor1.resizeImage(imageId, targetWidth, targetHeight);


        BufferedImage resizedImage = ImageIO.read(resizedFile);
        assertNotNull(resizedImage);
        assertEquals(targetWidth, resizedImage.getWidth());
        assertEquals(targetHeight, resizedImage.getHeight());
    }

    @Test
    void testResizeImageMatchesTargetDimensions2() throws Exception {
        String imageId = "photo1";
        int targetWidth = 150;
        int targetHeight = 1500;


        ImageProcessorImpl processor2 = new ImageProcessorImpl();
        File resizedFile = processor2.resizeImage(imageId, targetWidth, targetHeight);


        BufferedImage resizedImage = ImageIO.read(resizedFile);
        assertNotNull(resizedImage);
        assertEquals(targetWidth, resizedImage.getWidth());
        assertEquals(targetHeight, resizedImage.getHeight());
    }


    @Test
    void testcropImageMatchesTargetDimensions() throws Exception {
        String imageId = "photo1";
        int targetWidth = 500;
        int targetHeight = 800;


        ImageProcessorImpl processor3 = new ImageProcessorImpl();
        File resizedFile = processor3.cropImage(imageId, targetWidth, targetHeight);


        BufferedImage croppedImage = ImageIO.read(resizedFile);
        assertNotNull(croppedImage);
        assertEquals(targetWidth, croppedImage.getWidth());
        assertEquals(targetHeight, croppedImage.getHeight());
    }

    @Test
    void testcropImageMatchesTargetDimensions1() throws Exception {
        String imageId = "photo1";
        int targetWidth = 1500;
        int targetHeight = 800;


        ImageProcessorImpl processor4 = new ImageProcessorImpl();
        File resizedFile = processor4.cropImage(imageId, targetWidth, targetHeight);


        BufferedImage croppedImage = ImageIO.read(resizedFile);
        assertNotNull(croppedImage);
        assertEquals(targetWidth, croppedImage.getWidth());
        assertEquals(targetHeight, croppedImage.getHeight());
    }

    @Test
    void testcropImageMatchesTargetDimensions2() throws Exception {
        String imageId = "photo1";
        int targetWidth = 800;
        int targetHeight = 1500;


        ImageProcessorImpl processor5 = new ImageProcessorImpl();
        File resizedFile = processor5.cropImage(imageId, targetWidth, targetHeight);


        BufferedImage croppedImage = ImageIO.read(resizedFile);
        assertNotNull(croppedImage);
        assertEquals(targetWidth, croppedImage.getWidth());
        assertEquals(targetHeight, croppedImage.getHeight());
    }


    @Test
    void testgrayImageMatchesTargetDimensions() throws Exception {
        String imageId = "photo1";
        int targetWidth = 500;
        int targetHeight = 500;


        ImageProcessorImpl processor6 = new ImageProcessorImpl();
        File resizedFile = processor6.grayscale(imageId, targetWidth, targetHeight);


        BufferedImage croppedImage = ImageIO.read(resizedFile);
        assertNotNull(croppedImage);

        assertEquals(targetWidth, croppedImage.getWidth());
        assertEquals(targetHeight, croppedImage.getHeight());

         int x=10;
         int y=5;
        int rgb = croppedImage.getRGB(x, y);
        Color color = new Color(rgb);
        int red = color.getRed();
        int green = color.getGreen();
        int blue = color.getBlue();

        assertEquals(red,green);
        assertEquals(green,blue);
    }

}
