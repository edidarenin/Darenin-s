import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите выражение: ");
        String input = scanner.nextLine();


        try {
            System.out.println(calc(input));
        } catch (Exception e) {
            System.out.println("throws Exception");
        }
        scanner.close();
    }

    public static String calc(String input) {
        String[] exp = input.split(" ");

        if (exp.length != 3) throw new RuntimeException();

        int a = Integer.parseInt(exp[0]);
        int b = Integer.parseInt(exp[2]);
        String oper = exp[1];

        if (a < 1 || a > 10 || b < 1 || b > 10)
            throw new RuntimeException();

        int r = switch (oper) {
            case "+" -> a + b;
            case "-" -> a - b;
            case "*" -> a * b;
            case "/" -> a / b;
            default -> throw new RuntimeException();
        };
        return String.valueOf(r);
    }
}
