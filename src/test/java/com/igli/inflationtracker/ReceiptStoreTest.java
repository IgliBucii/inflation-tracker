package com.igli.inflationtracker;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ReceiptStoreTest {

    @TempDir
    Path tempDir;

    @Test
    void writesOneRowPerItem() throws Exception {
        Path csv = tempDir.resolve("items.csv");
        List<ReceiptParser.LineItem> items = List.of(
                new ReceiptParser.LineItem("Korektor tek 162", 69.0),
                new ReceiptParser.LineItem("Bllok Spiderman 808-24", 399.0));

        new ReceiptStore().writeCsv(csv, "receipt_01", items);

        List<String> lines = Files.readAllLines(csv);
        assertEquals(3, lines.size());
        assertEquals("receipt_id,item,price", lines.get(0));
        assertEquals("receipt_01,\"Korektor tek 162\",69.0", lines.get(1));
    }
}