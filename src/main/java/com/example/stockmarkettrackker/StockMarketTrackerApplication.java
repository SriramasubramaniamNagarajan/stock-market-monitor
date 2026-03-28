package com.example.stockmarkettrackker;

import com.example.stockmarkettrackker.model.PriceUpdate;
import com.example.stockmarkettrackker.service.MarketService;
import com.example.stockmarkettrackker.service.impl.MarketServiceImpl;
import com.example.stockmarkettrackker.utils.helper.CsvReader;

import java.util.List;
import java.util.Optional;

/**
 * The Stock Market Tracker Application.
 *
 * @author Sriramasubramaniam Nagarajan
 * @project stock-market-monitor
 * @since Java 1.7 Date: 28-03-2026
 */
public class StockMarketTrackerApplication {

    /**
     * The entry point of application.
     *
     * @param args the input arguments
     */
    public static void main(String[] args) {
        MarketService marketService = new MarketServiceImpl();
        List<PriceUpdate> priceUpdates = CsvReader.readStocks("src/main/resources/stocks.csv");
        System.out.println("------ Java 8 ----------");
        System.out.println("------ Printing price Updates ----------");
        marketService.printStocks(priceUpdates);
        System.out.println("------ Printing price Updates ----------");
        System.out.println("------ Filter High Value Stocks ----------");
         List<PriceUpdate> filtered = marketService.filterHighValueStocks(priceUpdates, 50000.00);
        marketService.printStocks(filtered);
        System.out.println("------ Filter High Value Stocks ----------");
        System.out.println("------ Find Latest Updated Stocks ----------");
        Optional<PriceUpdate> latestUpdate = marketService.findLatestUpdate(priceUpdates, "TCS");
        System.out.println("Latest Updated Stock : " + latestUpdate.get());
        System.out.println("------ Find Latest Updated Stocks ----------");
        System.out.println("------ Sort By Stock Price ----------");
        List<PriceUpdate> sorted = marketService.sortByPrice(priceUpdates);
        marketService.printStocks(sorted);
        System.out.println("------ Sort By Stock Price ----------");
        System.out.println("------ Java 8 ----------");
    }
}
