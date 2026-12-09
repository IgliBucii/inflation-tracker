package com.igli.inflationtracker;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReceiptParserTest {

    // Hand-cleaned copy of four items from the receipt
    private static final String SAMPLE = """
            Stilolaps me gome H2-23542-49
            20 1x 82.5 99
            Korektor tek 162
            20 1x 69 57.5 69
            Bllok Spiderman 808-24
            20 1x 399 332.5 399
            Gome H2-23542-46
            20 1x 26 20.83 26
            """;

    // Raw OCR output, copied as Tesseract produced it
    private static final String RAW_OCR = """
            Stilolaps me gome H2-23542-49
            20 1x 82.5 99
            Korektor tek 162
            20 1x 69 57.5 69
            Bllok Spiderman 808-24
            20 ix 399 332.5 399
            Gome H2-23542-46
            20 1x 26 20.83 2
            STILO VINSON 508
            20 1K - 59 4917 __ 59
            """;

    @Test
    void parsesNameAndTotalForEachItem() {
        List<ReceiptParser.LineItem> items = new ReceiptParser().parse(SAMPLE);

        assertEquals(4, items.size());
        assertEquals("Stilolaps me gome H2-23542-49", items.get(0).name());
        assertEquals(99.0, items.get(0).price());
        assertEquals(69.0, items.get(1).price());
        assertEquals(399.0, items.get(2).price());
        assertEquals(26.0, items.get(3).price());
    }

    @Test
    void parsesRawOcrOutput() {
        List<ReceiptParser.LineItem> items = new ReceiptParser().parse(RAW_OCR);

        System.out.println(items);
    }
}