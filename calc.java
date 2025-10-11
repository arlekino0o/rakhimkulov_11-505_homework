import java.util.Scanner;
public class hw_3 {
    public static void main(String[] args) {
        //собираем данные
        Scanner sc = new Scanner (System.in);

        System.out.println("Введите имя:");
        String name = sc.nextLine();

        System.out.println("Введите тип операции:");
        String oper = sc.next();

        System.out.println("Введите первое число:");
        double first = sc.nextDouble();

        System.out.println("Введите второе число:");
        double second = sc.nextDouble();

        double result = 0;
        boolean valid = true; //флаг корректности

        //производим вычисления
        switch(oper) {
            case "+":
                result = first + second;
                break;
            case "-":
                result = first - second;
                break;
            case "*":
                result = first * second;
                break;
            case "/":
                if (second != 0) {
                    result = first / second;
                } else {
                    System.out.println("На ноль делить нельзя!");
                    valid = false;
                }
            break;

            default:
                System.out.println("Калькулятор так не умеет(");
                valid = false;
        }

        if (valid == true) {
            System.out.println(name + ", ваш результат:" + result);
        }

        sc.close();
    }
}