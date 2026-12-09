package com.igli.inflationtracker;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Corrections {

    public static Map<String, Double> load(Path file) throws IOException {
        Map<String, Double> corrections = new HashMap<>();
        if (!Files.exists(file)) {
            return corrections;
        }
        List<String> lines = Files.readAllLines(file);
        for (String line : lines.subList(1, lines.size())) {
            int comma = line.lastIndexOf(',');
            if (comma < 0) {
                continue;
            }
            String name = line.substring(0, comma).trim();
            double price = Double.parseDouble(line.substring(comma + 1).trim());
            corrections.put(name, price);
        }
        return corrections;
    }

    public static List<ReceiptParser.LineItem> apply(
            List<ReceiptParser.LineItem> items, Map<String, Double> corrections) {
        return items.stream()
                .map(item -> corrections.containsKey(item.name())
                        ? new ReceiptParser.LineItem(item.name(), corrections.get(item.name()))
                        : item)
                .toList();
    }
}