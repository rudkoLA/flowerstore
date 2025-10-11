package ua.edu.ucu.flowerstore;

public class FlowerSpec {
    private double sepalLength;
    private String color;
    private FlowerType flowerType;

    public FlowerSpec(double sepalLength, FlowerColor color, FlowerType flowerType) {
        this.sepalLength = sepalLength;
        this.color = color.toString();
        this.flowerType = flowerType;
    }

    public FlowerSpec(Flower other) {
        this.sepalLength = other.getSepalLength();
        this.color = other.getColor();
        this.flowerType = other.getFlowerType();
    }

    public boolean equals(FlowerSpec other) {
        if (other == null) {
            return false;
        }
        return Double.compare(this.sepalLength, other.sepalLength) == 0
                && this.color == other.color
                && this.flowerType == other.flowerType;
    }
}
