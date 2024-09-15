import creational.prototype.Circle;
import creational.prototype.Rectangle;
import structural.adapter.RoundHole;
import structural.adapter.RoundPeg;
import structural.adapter.SquarePeg;
import structural.adapter.SquarePegAdapter;

public class Main {
    public static void main(String[] args) {
        RoundHole roundHole = new RoundHole();
        roundHole.setRadius(10);

        RoundPeg roundPeg = new RoundPeg();
        roundPeg.setRadius(10);

        System.out.println(roundHole.fits(roundPeg));

        SquarePeg squarePeg = new SquarePeg();
        squarePeg.setWidth(100);
        SquarePegAdapter squarePegAdapter = new SquarePegAdapter(squarePeg);
        System.out.println(roundHole.fits(squarePegAdapter));
    }
}