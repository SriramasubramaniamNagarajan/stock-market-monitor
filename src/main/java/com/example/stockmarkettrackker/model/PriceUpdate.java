package com.example.stockmarkettrackker.model;

import java.time.Instant;

/**
 * The type Price update.
 *
 * @author Sriramasubramaniam Nagarajan
 * @project stock-market-monitor
 * @since Java 1.7 Date: 28-03-2026
 */
public class PriceUpdate {

    private final String symbol;

    private final Double price;

    private final Instant timeStamp;

    /**
     * Instantiates a new Price update.
     *
     * @param symbol    the symbol
     * @param price     the price
     * @param timeStamp the time stamp
     */
    public PriceUpdate(String symbol, Double price, Instant timeStamp) {
        this.symbol = symbol;
        this.price = price;
        this.timeStamp = timeStamp;
    }

    /**
     * Gets symbol.
     *
     * @return the symbol
     */
    public String getSymbol() {
        return symbol;
    }

    /**
     * Gets price.
     *
     * @return the price
     */
    public Double getPrice() {
        return price;
    }

    /**
     * Gets time stamp.
     *
     * @return the time stamp
     */
    public Instant getTimeStamp() {
        return timeStamp;
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override
    public int hashCode() {
        return super.hashCode();
    }

    @Override
    public String toString() {
        return String.format("PriceUpdate : [Symbol : %s Price : %.2f at TimeStamp : %s ]",
                this.symbol, this.price, this.timeStamp);
    }
}
