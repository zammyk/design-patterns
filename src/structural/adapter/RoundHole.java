package structural.adapter;

public class RoundHole {
    private double radius;

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public boolean fits(RoundPeg roundPeg) {
        return roundPeg.getRadius() <= this.radius;
    }
}
