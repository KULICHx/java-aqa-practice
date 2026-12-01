package task5;

import java.util.concurrent.CompletableFuture;

public class DataAggregator {

    public ProductInfo aggregateProductInfo(String productName) {
        CompletableFuture<Double> priceFuture = CompletableFuture
                .supplyAsync(DataAggregator::fetchPrice)
                .exceptionally(ignored -> 0.0);

        CompletableFuture<String> descriptionFuture = CompletableFuture
                .supplyAsync(DataAggregator::fetchDescription)
                .exceptionally(ignored -> "Нет данных");

        CompletableFuture<Double> ratingFuture = CompletableFuture
                .supplyAsync(DataAggregator::fetchRating)
                .exceptionally(ignored -> 0.0);

        CompletableFuture<ProductInfo> productFuture = CompletableFuture
                .allOf(priceFuture, descriptionFuture, ratingFuture)
                .thenApply(ignored -> new ProductInfo(
                        productName,
                        priceFuture.join(),
                        descriptionFuture.join(),
                        ratingFuture.join()
                ));

        return productFuture.join();
    }

    private static double fetchPrice() {
        simulateRequest("Ошибка получения цены");
        return 899.99;
    }

    private static String fetchDescription() {
        simulateRequest("Ошибка получения описания");
        return "Игровой ноутбук";
    }

    private static double fetchRating() {
        simulateRequest("Ошибка получения рейтинга");
        return 4.5;
    }

    private static void simulateRequest(String errorMessage) {
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Запрос прерван", e);
        }

        if (Math.random() < 0.2) {
            throw new RuntimeException(errorMessage);
        }
    }
}
