package ua.edu.ucu.flowerstore;

public class Main {
    public static void main(String[] args) {
        Flower rose = new Flower(100, FlowerColor.RED, 100, FlowerType.ROSE);

        FlowerPack fpack1 = new FlowerPack(rose, 10);
        FlowerPack fpack2 = new FlowerPack(rose, 10);
        FlowerPack fpack3 = new FlowerPack(rose, 10);
        FlowerPack fpack4 = new FlowerPack(rose, 10);

        FlowerBucket fBucket = new FlowerBucket();
        fBucket.add(fpack1);
        fBucket.add(fpack2);
        fBucket.add(fpack3);
        fBucket.add(fpack4);
    }
}