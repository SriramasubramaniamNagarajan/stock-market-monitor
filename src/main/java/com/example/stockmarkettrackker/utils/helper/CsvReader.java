package com.example.stockmarkettrackker.utils.helper;

import com.example.stockmarkettrackker.model.PriceUpdate;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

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
        try (Stream<String> lines = Files.lines(Paths.get(filePath))) {
            return lines.filter(line -> !line.isEmpty())
                    .map(line -> line.split(","))
                    .filter(values -> values.length >= 3)
                    .map(CsvReader::mapToPriceUpdate)
                    .collect(Collectors.toList());
        } catch (IOException e) {
            System.err.println("Fatal: CSV File Not Found or Error while reading CSV File");
        }
        return priceUpdates;
    }

    private static PriceUpdate mapToPriceUpdate(String[] values) {
        String symbol = values[0].trim();
        Double price = Double.parseDouble(values[1].trim());
        Instant timeStamp = Instant.parse(values[2].trim());
        return new PriceUpdate(symbol, price, timeStamp);
    }

}
