package com.example.stockmarkettrackker.service;

import com.example.stockmarkettrackker.model.PriceUpdate;

import java.util.List;
import java.util.Optional;

/**
 * The interface Market service.
 *
 * @author Sriramasubramaniam Nagarajan
 * @project stock-market-monitor
 * @since Java 1.7 Date: 28-03-2026
 */
public interface MarketService {

    /**
     * Print stocks.
     *
     * @param updates the updates
     */
    void printStocks(List<PriceUpdate> updates);

    /**
     * Filter high value stocks list.
     *
     * @param updates   the updates
     * @param threshold the threshold
     * @return the list
     */
    List<PriceUpdate> filterHighValueStocks(List<PriceUpdate> updates, Double threshold);

    /**
     * Find latest update price update.
     *
     * @param updates the updates
     * @param symbol  the symbol
     * @return the price update
     */
    Optional<PriceUpdate> findLatestUpdate(List<PriceUpdate> updates, String symbol);

    /**
     * Sort by price list.
     *
     * @param updates the updates
     * @return the list
     */
    List<PriceUpdate> sortByPrice(List<PriceUpdate> updates);

}
