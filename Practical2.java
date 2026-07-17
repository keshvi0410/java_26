public class Practical2 {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        // Arthematic operator
        System.out.println("Arthematic operator");
        System.out.println("Addition = " + (a + b));
        System.out.println("Subraction = " + (a - b));
        System.out.println("Multiplication = " + (a * b));
        System.out.println("Division = " + (a / b));
        System.out.println("Module = " + (a % b));
        System.out.println();

        // Relational operator
        System.out.println("Relational operators");
        System.out.println("a==b: " + (a == b));
        System.out.println("a!=b: " + (a != b));
        System.out.println("a>b: " + (a > b));
        System.out.println("a<b: " + (a < b));
        System.out.println("a>=b: " + (a >= b));
        System.out.println("a<=b: " + (a <= b));
        System.out.println();

        // logical operator
        boolean x = true;
        boolean y = false;
        System.out.println("Logical Operator");
        System.out.println("x&&y = " + (x && y));
        System.out.println("x||y = " + (x || y));
        System.out.println("!x = " + (!x));

        int c = 10;
        System.out.println("Unary Operator");
        System.out.println("Original value:" + c);
        System.out.println("Unary Plus:" + (+c));
        System.out.println("Unary Minus:" + (-c));
        System.out.println("Pre Increment:" + (++c));
        System.out.println("Post Increment:" + (c++));
        System.out.println("After Post increment:" + c);
        System.out.println("Pre Decrement:" + (--c));
        System.out.println("Post Decrement:" + (c--));
        System.out.println("After Post Decrement:" + c);
        System.out.println();

        //Bitwise Operator
        int p=5;
        int q=3;
        System.out.println("Bitwise operator");
        System.out.println("p&q = "+(p&q));
        System.out.println("p|q = "+(p|q));
        System.out.println("p*q = "+(p*q));
        System.out.println("~p = "+(~p));
        System.out.println("p<<1 = "+(p<<1));
        System.out.println("p>>1 = "+(p>>1));

    }
}