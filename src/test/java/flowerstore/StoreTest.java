package flowerstore;

import java.util.List;
import java.util.Random;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.Assertions;

import ua.edu.ucu.flowerstore.Flower;
import ua.edu.ucu.flowerstore.FlowerBucket;
import ua.edu.ucu.flowerstore.FlowerPack;
import ua.edu.ucu.flowerstore.Rose;
import ua.edu.ucu.flowerstore.Store;

public class StoreTest {
    private static final Random RANDOM_GENERATOR = new Random();
    private static final int MAX_PRICE = 100;
    private static final int MAX_SEPAL = 10;
    private static final int MAX_AMOUNT = 10;

    @Test
    public void testStore() {
        Flower rose = new Rose();
        rose.setPrice(RANDOM_GENERATOR.nextInt(MAX_PRICE));
        rose.setSepalLength(RANDOM_GENERATOR.nextInt(MAX_SEPAL));

        FlowerPack fpackA = new FlowerPack(rose, RANDOM_GENERATOR.nextInt(MAX_AMOUNT));
        FlowerPack fpackB = new FlowerPack(rose, RANDOM_GENERATOR.nextInt(MAX_AMOUNT));
        FlowerPack fpackC = new FlowerPack(rose, RANDOM_GENERATOR.nextInt(MAX_AMOUNT));
        FlowerPack fpackD = new FlowerPack(rose, RANDOM_GENERATOR.nextInt(MAX_AMOUNT));

        FlowerBucket fBucket = new FlowerBucket();
        fBucket.add(fpackA);
        fBucket.add(fpackB);
        fBucket.add(fpackC);
        fBucket.add(fpackD);

        Store flowerStore = new Store();
        flowerStore.addBucket(fBucket);
        List<FlowerBucket> result = flowerStore.search(rose.getFlowerSpec());
        Assertions.assertEquals(result.size(), 1);
        Assertions.assertEquals(fBucket, flowerStore.search(rose.getFlowerSpec()).get(0));
    }
}