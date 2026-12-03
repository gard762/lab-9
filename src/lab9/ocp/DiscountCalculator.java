package lab9.ocp;

public class DiscountCalculator {
    public double calculateDiscount(double price, DiscountStrategy strategy) {
        return strategy.calculate(price);
    }
}