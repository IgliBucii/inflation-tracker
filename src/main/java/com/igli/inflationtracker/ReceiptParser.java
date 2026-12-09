package com.igli.inflationtracker;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ReceiptParser {

    public record LineItem(String name, double price) {}

    // A quantity line looks like: "20 1x 82.5 99" (VAT rate, quantity, amounts)
    // The last number on the line is the item total.
    private static final Pattern QUANTITY_LINE = Pattern.compile(
            "^\\s*\\d{1,2}\\s+[1iIl]\\s*[xXkK]\\b.*?(\\d+(?:[.,]\\d+)?)\\s*$");

    public List<LineItem> parse(String text) {
        List<LineItem> items = new ArrayList<>();
        String pendingName = null;

        for (String raw : text.split("\\R")) {
            String line = raw.trim();
            if (line.isEmpty()) {
                continue;
            }

            Matcher m = QUANTITY_LINE.matcher(line);
            if (m.matches() && pendingName != null) {
                double price = Double.parseDouble(m.group(1).replace(',', '.'));
                items.add(new LineItem(pendingName, price));
                pendingName = null;
            } else {
                pendingName = line.replaceAll("[\\s,]+$", "");
            }
        }
        return items;
    }
}