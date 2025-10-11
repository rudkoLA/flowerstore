package ua.edu.ucu.flowerstore;

import java.util.ArrayList;
import java.util.List;

public class Store {
    List<FlowerBucket> buckets = new ArrayList<FlowerBucket>();
    List<FlowerPack> packs = new ArrayList<FlowerPack>();

    public List<Object> Search(FlowerSpec spec) {
        List<Object> results = new ArrayList<Object>();

        for (FlowerBucket bucket: buckets ) {
            if (bucket.contains(spec)) {
                results.add(bucket);
            }
        }

        return results;
    }
}
