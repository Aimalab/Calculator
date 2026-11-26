

public class Main {
    public static void main(String[] args) {

        int[] nums = inputNum();
        exampleInterface1(nums);
    }

    private static void exampleInterface1(int[] nums) {
        ICalculator calc = new Adder();
        System.out.println("Сумма: " + calc.calculate(nums[0], nums[1]));

        calc = new Subtractor();
        System.out.println("Вычитание: " + calc.calculate(nums[0], nums[1]));

        calc = new Multiplier();
        System.out.println("Умножение: " + calc.calculate(nums[0], nums[1]));

        calc = new Divider();
        if (nums[1] == 0) {
            System.out.println("На ноль делить нельзя!");
        }
        else {
            System.out.println("Деление: " + calc.calculate(nums[0], nums[1]));
        }

        calc = new LogExample();
        System.out.println("Логарифм: " + calc.calculate(nums[0], nums[1]));

    }

    public static int[] inputNum() {
        int a = Integer.parseInt(IO.readln("Введите первое целочисленное число: "));
        int b = Integer.parseInt(IO.readln("Введите второе целочисленное число: "));
        return new int[]{a, b};
    }
}









