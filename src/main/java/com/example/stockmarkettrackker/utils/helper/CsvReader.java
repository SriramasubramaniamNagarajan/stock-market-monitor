package com.example.stockmarkettrackker.utils.helper;

import com.example.stockmarkettrackker.model.PriceUpdate;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * The Csv Reader reads CSV File.
 *
 * @author Sriramasubramaniam Nagarajan
 * @project stock-market-monitor
 * @since Java 1.7 Date: 28-03-2026
 */
public class CsvReader {
    /**
     * Read stocks csv reader.
     *
     * @param filePath the file path
     * @return the csv reader
     */
    public static List<PriceUpdate> readStocks(String filePath) {
        List<PriceUpdate> priceUpdates = new ArrayList<>();
        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath))) {
            String line = null;
            while ((line = bufferedReader.readLine()) != null) {
                String[] values = line.split(",");
                if (values.length >= 3) {
                    try {
                        String symbol = values[0].trim();
                        Double price = Double.parseDouble(values[1].trim());
                        Long timeStamp = Long.parseLong(values[2].trim());
                        priceUpdates.add(new PriceUpdate(symbol, price, timeStamp));
                    } catch (NumberFormatException numberFormatException) {
                        System.err.println("Bad Metric Received and hence skipping reading stocks");
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Fatal: CSV File Not Found or Error while reading CSV File");
        }
        return priceUpdates;
    }

}
