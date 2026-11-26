public class Multiplier implements ICalculator {
    @Override
    public int calculate(int a, int b) {
        int multi = a*b;
        return multi;
    }
}
