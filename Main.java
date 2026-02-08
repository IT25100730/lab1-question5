public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        int expr1 = c.square(c.add(c.multiply(3, 4), c.multiply(5, 7)));
        int expr2 = c.add(c.square(c.add(4, 7)), c.square(c.add(8, 3)));
        System.out.println(expr1);
        System.out.println(expr2);
    }
}