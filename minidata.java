import java.util.Scanner;

public class minidata {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Сколько будет пользователей в базе?");
        int users_quan = sc.nextInt();
        sc.nextLine(); // очистим буфер

        String[][] users_data = new String[users_quan][5];

        // Ввод данных
        for (int i = 0; i < users_quan; i++) {
            System.out.println("Введите данные пользователя " + (i + 1) + ":");

            System.out.print("Имя: ");
            users_data[i][0] = sc.nextLine();

            System.out.print("Возраст: ");
            users_data[i][1] = sc.nextLine();

            System.out.print("Email: ");
            users_data[i][2] = sc.nextLine();

            System.out.print("Профессия: ");
            users_data[i][3] = sc.nextLine();

            System.out.print("Университет: ");
            users_data[i][4] = sc.nextLine();
        }

        // Самое длинное имя
        String longest_name = users_data[0][0];
        for (int i = 1; i < users_quan; i++) {
            if (users_data[i][0].length() > longest_name.length()) {
                longest_name = users_data[i][0];
            }
        }
        System.out.println("Самое длинное имя: " + longest_name);

        // Средний возраст
        int sum_age = 0;
        for (int i = 0; i < users_quan; i++) {
            sum_age += Integer.parseInt(users_data[i][1]);
        }
        int mid_age = sum_age / users_quan;
        System.out.println("Средний возраст: " + mid_age);

        // Почта до знака "@"
        System.out.println("\nЧасти email до @:");
        for (int i = 0; i < users_quan; i++) {
            String email = users_data[i][2];
            if (email.contains("@")) {
                String email_part = email.substring(0, email.indexOf("@"));
                System.out.println(email_part);
            } else {
                System.out.println("Неверный формат email у пользователя " + (i + 1));
            }
        }

        // Уникальные профессии
        System.out.println("\nУникальные профессии:");
        for (int i = 0; i < users_quan; i++) {
            String job = users_data[i][3];
            boolean already_shown = false;

            for (int j = 0; j < i; j++) {
                if (users_data[j][3].equals(job)) {
                    already_shown = true;
                    break;
                }
            }

            if (!already_shown) {
                System.out.println(job);
            }
        }

        sc.close();
    }
}