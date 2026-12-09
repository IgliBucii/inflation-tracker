package com.igli.inflationtracker;

import net.sourceforge.tess4j.Tesseract;
import net.sourceforge.tess4j.TesseractException;
import org.opencv.core.Mat;
import org.opencv.imgcodecs.Imgcodecs;
import org.opencv.imgproc.Imgproc;

import java.io.File;
import java.nio.file.Path;
import java.util.List;
import java.util.Map;

public class Main {

    public static void main(String[] args) throws Exception {
        nu.pattern.OpenCV.loadLocally();

        String receiptPath = "C:\\Users\\iglib\\IdeaProjects\\inflation-tracker\\data\\receipts\\receipt_01.jpg";
        String cleanPath = "C:\\Users\\iglib\\IdeaProjects\\inflation-tracker\\data\\receipts\\receipt_01_clean.png";
        Path csvPath = Path.of("data", "items.csv");

        String text = runOcr(receiptPath, cleanPath);
        List<ReceiptParser.LineItem> parsed = new ReceiptParser().parse(text);
        Map<String, Double> corrections = Corrections.load(Path.of("data", "corrections.csv"));
        List<ReceiptParser.LineItem> items = Corrections.apply(parsed, corrections);

        new ReceiptStore().writeCsv(csvPath, "receipt_01", items);

        System.out.println("Saved " + items.size() + " items to " + csvPath.toAbsolutePath());
    }

    private static String runOcr(String receiptPath, String cleanPath) throws TesseractException {
        Mat image = Imgcodecs.imread(receiptPath);
        if (image.empty()) {
            throw new IllegalArgumentException("Could not open " + receiptPath);
        }

        Mat gray = new Mat();
        Imgproc.cvtColor(image, gray, Imgproc.COLOR_BGR2GRAY);

        Mat thresh = new Mat();
        Imgproc.threshold(gray, thresh, 0, 255,
                Imgproc.THRESH_BINARY | Imgproc.THRESH_OTSU);
        Imgcodecs.imwrite(cleanPath, thresh);

        Tesseract tesseract = new Tesseract();
        tesseract.setDatapath("C:\\Program Files\\Tesseract-OCR\\tessdata");
        return tesseract.doOCR(new File(cleanPath));
    }
}