package com.igli.inflationtracker;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReceiptParserTest {

    // Hand-cleaned copy of three lines from the OCR output
    private static final String SAMPLE = """
            Stilolaps me gome H2-23542-49
            20 1x 82.5 99
            Korektor tek 162
            20 1x 69 57.5 69
            Bllok Spiderman 808-24
            20 1x 399 332.5 399
            """;

    @Test
    void parsesNameAndTotalForEachItem() {
        List<ReceiptParser.LineItem> items = new ReceiptParser().parse(SAMPLE);

        assertEquals(3, items.size());
        assertEquals("Stilolaps me gome H2-23542-49", items.get(0).name());
        assertEquals(99.0, items.get(0).price());
        assertEquals(69.0, items.get(1).price());
        assertEquals(399.0, items.get(2).price());
    }
}