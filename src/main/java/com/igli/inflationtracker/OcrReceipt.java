package com.igli.inflationtracker;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

import java.io.File;

public class OcrReceipt {

    public static void main(String[] args) throws TesseractException {
        nu.pattern.OpenCV.loadLocally();

        Mat image = Imgcodecs.imread("C:\\Users\\iglib\\IdeaProjects\\inflation-tracker\\data\\receipts\\receipt_01.jpg");
        if (image.empty()) {
            throw new IllegalArgumentException("Could not open data/receipts/receipt_01.jpg");
        }

        Mat gray = new Mat();
        Imgproc.cvtColor(image, gray, Imgproc.COLOR_BGR2GRAY);

        Mat thresh = new Mat();
        Imgproc.threshold(gray, thresh, 0, 255,
                Imgproc.THRESH_BINARY | Imgproc.THRESH_OTSU);

        String cleanPath = "C:\\Users\\iglib\\IdeaProjects\\inflation-tracker\\data\\receipts\\receipt_01_clean.png";
        Imgcodecs.imwrite(cleanPath, thresh);

        Tesseract tesseract = new Tesseract();
        tesseract.setDatapath("C:\\Program Files\\Tesseract-OCR\\tessdata");

        String text = tesseract.doOCR(new File(cleanPath));
        System.out.println(text);
    }
}