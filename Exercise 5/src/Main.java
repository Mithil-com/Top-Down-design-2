import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        addNumbers();
    }

    public static void addNumbers() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Enter first 2 numbers for calculations then enter 3rd number for type of calculation");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();
        System.out.println(calculate(a, b, c));
    }

    public static int calculate(int a, int b, int c) {
        if (c == 3) {
            return AddNumbers(a, b, c);
        } else if (c == 2) {
            return subtractNumbers(a, b, c);
        } else if (c == 1) {
            return Multiplynumbers(a, b, c);
        } else {
            return 0;
        }
    }

public static int AddNumbers(int a, int b, int c) {
        return a + b;
}

public static int subtractNumbers(int a, int b, int c) {
       return a-b;
}

public static int Multiplynumbers(int a, int b, int c) {
    return a * b;
    }
}


