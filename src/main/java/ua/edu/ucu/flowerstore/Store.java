package ua.edu.ucu.flowerstore;

import java.util.ArrayList;
import java.util.List;

public class Store {
    List<FlowerBucket> buckets = new ArrayList<FlowerBucket>();
    List<FlowerPack> packs = new ArrayList<FlowerPack>();
    List<Flower> flowers = new ArrayList<Flower>();

    public List<Object> Search(FlowerSpec spec) {
        List<Object> results = new ArrayList<Object>();

        for (FlowerBucket bucket : buckets) {
            if (bucket.contains(spec)) {
                results.add(bucket);
            }
        }

        for (FlowerPack pack : packs) {
            if (pack.contains(spec)) {
                results.add(pack);
            }
        }

        for (Flower flower : flowers) {
            if (flower.getFlowerSpec() == spec) {
                results.add(flower);
            }
        }

        return results;
    }
}
