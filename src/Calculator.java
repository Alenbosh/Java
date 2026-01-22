public class Calculator {
    int Calc() {
        int a = 10, b = 20, add = a + b;
        return add;
    }

    int Calc(int a, int b, int c) {
        int Sub;
        Sub = a - (b - c);
        return Sub;
    }

    int Calc(int a, int b, int c, int d) {
        int multiply;
        multiply = a * b * b * d;
        return multiply;
    }

    int Calc(int a, int b) {
        int divide;
        divide = a / b;
        return divide;
    }

    public static void main(String[] args) {
        Calculator obj = new Calculator();
        int p = obj.Calc();
        System.out.println("Addition of two number:" + p);
        int q = obj.Calc(30, 15, 5);
        System.out.println("Addition of two number:" + q);
        int r = obj.Calc(10, 20, 5, 4);
        System.out.println("Multiplication of a number:" + r);
        int s = obj.Calc(50, 10);
        System.out.println("Division of number is:" + s);
    }
}
