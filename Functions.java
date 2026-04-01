public class Functions{
    public static int add(int a, int b){
        return a + b;
    }
    public static int sub(int a, int b){
        return a - b;
    }
    public static int mul(int a, int b){
        return a * b;
    }
    public static double div(int a, int b){
        if (b != 0){
            return (double) a / b;
        }
        else{
            return 0;
        }
    }
    public static int fact(int n){
        int f = 1;
        for (int i =1; i <= n; i++){
            f *= i;
        }
        return f;
    }

    public static void main(String[] args) {
        int sum = add(20, 10);
        int diff = sub(30, 5);
        int product = mul(56, 67);
        double quotient = div(68, 22);
        int factorial = fact(7);

        System.out.println("Sum: " + sum);
        System.out.println("Difference: " + diff);
        System.out.println("Product: " + product);
        System.out.println("Quotient: " + quotient);
        System.out.println("Factorial of 7 is " + factorial);
    }
}