
public class LogExample implements ICalculator {

    public int log(int a, int b) {
        return (int) ((int) Math.log(a) / Math.log(b));
    }

    @Override
    public int calculate (int a, int b) {
        return log(a, b);
    }
}
