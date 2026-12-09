# Inflation Tracker

A Java tool that reads grocery receipt photos, extracts the items and prices with OCR, saves them to CSV, and compares price changes with official CPI data.

## How it works

1. **Image cleanup:** OpenCV converts each photo to grayscale.
2. **OCR:** Tess4J runs Tesseract to read the text.
3. **Parsing:** `ReceiptParser` handles two receipt layouts, one with the name and price on separate lines and one with them on the same line.
4. **Corrections:** `corrections.csv` holds manual fixes for prices OCR misreads.
5. **Storage:** `ReceiptStore` writes one CSV row per item, with receipt ID, date, item, and price.
6. **Analysis:** `Analysis` compares each repeated item's price change with the CPI change for the same months.

## Setup

Requirements: Java 17 or newer, Maven, and Tesseract OCR installed on your system.

```bash
mvn compile
mvn test
```

## Usage

Run `Main` from IntelliJ with the receipt ID and date as program arguments, for example `receipt_01 2017-07-03`.

```bash
java -cp target/classes com.igli.inflationtracker.Main receipt_01 2017-07-03
```

This writes `data/items_receipt_01.csv`. Run `Analysis` to compare repeated items with the CPI data in `data/cpi.csv`.

## Sample output

Parsed items from a US receipt:

```
receipt_id,date,item,price
receipt_02,2017-07-03,"19-728 Battery 18V 3.0Ah",65.92
receipt_02,2017-07-03,"74-013 Hard EVA Travel Case",9.99
receipt_02,2017-07-03,"18-326 70 in 1 Magnetic Driver Kit",23.99
```

## Limitations

- OCR errors are corrected manually through `corrections.csv`.
- The comparison needs the same items bought over several months to be meaningful.
- The CPI comparison uses official data for the receipt's country, so compare only receipts from the same country and period.

## Roadmap

- Record quantity and unit price, not just line totals.
- Check that the parsed items add up to the receipt total.
- Add a chart of price changes over time.