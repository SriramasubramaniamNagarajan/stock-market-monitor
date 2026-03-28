package com.example.stockmarkettrackker.service.impl;

import com.example.stockmarkettrackker.model.PriceUpdate;
import com.example.stockmarkettrackker.service.MarketService;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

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
        for (PriceUpdate priceUpdate : updates) {
            System.out.println("Symbol : " + priceUpdate.getSymbol() + " Price : " + priceUpdate.getPrice()
                    + " TimeStamp : " + priceUpdate.getTimeStamp());
        }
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
        List<PriceUpdate> highValueStocks = new ArrayList<>();
        for (PriceUpdate priceUpdate : updates) {
            if (priceUpdate.getPrice() > threshold) {
                highValueStocks.add(priceUpdate);
            }
        }
        return highValueStocks;
    }

    /**
     * Find latest update price update.
     *
     * @param updates the updates
     * @param symbol  the symbol
     * @return the price update
     */
    @Override
    public PriceUpdate findLatestUpdate(List<PriceUpdate> updates, String symbol) {
        PriceUpdate latestPriceUpdate = updates.get(0);
        for (PriceUpdate priceUpdate : updates) {
            if (priceUpdate.getTimeStamp() > latestPriceUpdate.getTimeStamp()) {
                latestPriceUpdate = priceUpdate;
            }
        }
        return latestPriceUpdate;
    }

    /**
     * Sort by price list.
     *
     * @param updates the updates
     * @return the list
     */
    @Override
    public List<PriceUpdate> sortByPrice(List<PriceUpdate> updates) {
        Collections.sort(updates, new Comparator<PriceUpdate>() {
            @Override
            public int compare(PriceUpdate o1, PriceUpdate o2) {
                return Double.compare(o1.getPrice(), o2.getPrice());
            }
        });
        return updates;
    }

}
