package ua.edu.ucu.flowerstore;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Setter
@AllArgsConstructor
public class Flower {
    @Getter
    private double sepalLength;
    private FlowerColor color;
    @Getter
    private double price;
    @Getter
    private FlowerType flowerType;

    public String getColor() {
        return color.toString();
    }

    public Flower(Flower flower) {
        sepalLength = flower.sepalLength;
        color = flower.color;
        price = flower.price;
        flowerType = flower.flowerType;
    }

    public Flower() {
        sepalLength = 0;
        color = FlowerColor.WHITE;
        price = 0;
        flowerType = FlowerType.CHAMOMILE;
    }

    public FlowerSpec getFlowerSpec() {
        return new FlowerSpec(this);
    }
}