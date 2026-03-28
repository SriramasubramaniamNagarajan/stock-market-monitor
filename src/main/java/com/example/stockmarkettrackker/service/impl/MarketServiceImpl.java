package com.example.stockmarkettrackker.service.impl;

import com.example.stockmarkettrackker.model.PriceUpdate;
import com.example.stockmarkettrackker.service.MarketService;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

/**
 * The Market Service Implementation class.
 *
 * @author Sriramasubramaniam Nagarajan
 * @project stock-market-monitor
 * @since Java 1.7 Date: 28-03-2026
 */
public class MarketServiceImpl implements MarketService {

    /**
     * Print stocks.
     *
     * @param updates the updates
     */
    @Override
    public void printStocks(List<PriceUpdate> updates) {
        updates.forEach(priceUpdate -> System.out.println(priceUpdate.toString()));
    }

    /**
     * Filter high value stocks list.
     *
     * @param updates   the updates
     * @param threshold the threshold
     * @return the list
     */
    @Override
    public List<PriceUpdate> filterHighValueStocks(List<PriceUpdate> updates, Double threshold) {
        return updates.stream()
                .filter(priceUpdate -> priceUpdate.getPrice() > threshold)
                .collect(Collectors.toList());
    }

    /**
     * Find latest update price update.
     *
     * @param updates the updates
     * @param symbol  the symbol
     * @return the price update
     */
    @Override
    public Optional<PriceUpdate> findLatestUpdate(List<PriceUpdate> updates, String symbol) {
        return updates.stream()
                .filter(priceUpdate -> priceUpdate.getSymbol().equalsIgnoreCase(symbol))
                .max(Comparator.comparing(PriceUpdate::getTimeStamp));
    }

    /**
     * Sort by price list.
     *
     * @param updates the updates
     * @return the list
     */
    @Override
    public List<PriceUpdate> sortByPrice(List<PriceUpdate> updates) {
        updates.sort(Comparator.comparingDouble(PriceUpdate::getPrice));
        return updates;
    }

}
