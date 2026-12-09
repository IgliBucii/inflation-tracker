package com.igli.inflationtracker;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;

public class ReceiptStore {

    public void writeCsv(Path file, String receiptId, List<ReceiptParser.LineItem> items)
            throws IOException {
        StringBuilder csv = new StringBuilder("receipt_id,item,price\n");
        for (ReceiptParser.LineItem item : items) {
            csv.append(receiptId).append(',')
                    .append('"').append(item.name().replace("\"", "\"\"")).append('"').append(',')
                    .append(item.price()).append('\n');
        }
        Files.createDirectories(file.getParent());
        Files.writeString(file, csv.toString(), StandardCharsets.UTF_8);
    }
}