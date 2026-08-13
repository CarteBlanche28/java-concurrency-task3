import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ThreadLocalRandom;

public class DataAggregator {

    private double fetchPrice(String productName) {
        simulateWork();

        if (ThreadLocalRandom.current().nextDouble() < 0.2) {
            throw new RuntimeException("Price service error");
        }

        return 899.99;
    }

    private String fetchDescription(String productName) {
        simulateWork();

        if (ThreadLocalRandom.current().nextDouble() < 0.2) {
            throw new RuntimeException("Description service error");
        }

        return "HP ProBook 460 G11";
    }

    private double fetchRating(String productName) {
        simulateWork();

        if (ThreadLocalRandom.current().nextDouble() < 0.2) {
            throw new RuntimeException("Rating service error");
        }

        return 4.7;
    }

    private void simulateWork() {
        try {
            int delay = ThreadLocalRandom.current()
                    .nextInt(1000, 3000);

            Thread.sleep(delay);

        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public ProductInfo aggregateProductInfo(String productName) {

        CompletableFuture<Double> priceFuture =
                CompletableFuture
                        .supplyAsync(() -> fetchPrice(productName))
                        .exceptionally(ex -> {
                            System.out.println("Failed to fetch price: " + ex.getMessage());

                            return 0.0;
                        });

        CompletableFuture<String> descriptionFuture =
                CompletableFuture
                        .supplyAsync(() -> fetchDescription(productName))
                        .exceptionally(ex -> {
                            System.out.println("Failed to fetch description: " + ex.getMessage());

                            return "Нет данных";
                        });

        CompletableFuture<Double> ratingFuture =
                CompletableFuture
                        .supplyAsync(() -> fetchRating(productName))
                        .exceptionally(ex -> {
                            System.out.println("Failed to fetch rating: " + ex.getMessage());

                            return 0.0;
                        });

        CompletableFuture.allOf(
                priceFuture,
                descriptionFuture,
                ratingFuture
        ).join();

        double price = priceFuture.join();
        String description = descriptionFuture.join();
        double rating = ratingFuture.join();

        return new ProductInfo(
                productName,
                price,
                description,
                rating
        );
    }
}
