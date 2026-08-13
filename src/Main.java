void main() {
    DataAggregator aggregator = new DataAggregator();

    ProductInfo productInfo =
            aggregator.aggregateProductInfo("Ноутбук");

    System.out.println(productInfo);
}
