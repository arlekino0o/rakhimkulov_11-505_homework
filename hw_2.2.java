 public class hw_2.2 {
    public static void main(String[] args) {
        boolean pass = false; //флаг, если нашли место - меняем на true, чтобы другие не сели на то же место

        int vanya = 0;
        int andrei = 0;
        int katya = 0;
        int vika = 0;

        int bil = 300; // сумма билета
        int sum_bil = 0; // сумма всех билетов

        for (int i = 1; i <= 30; i++) { // перебираем ряд от 1 до 30
            pass = false;

            // проверяем, что место свободное
            if (!((i >= 1 && i <= 7) || (i >= 11 && i <= 13) || (i >= 15 && i <= 17) 
               || (i >= 22 && i <= 24) || (i >= 26 && i <= 30))) {

                if (vanya == 0 && !pass) {
                    vanya = i;
                    pass = true;
                } else if (andrei == 0 && vanya != 0 && !pass) {
                    andrei = i;
                    pass = true;
                } else if (katya == 0 && andrei != 0 && !pass) {
                    katya = i;
                    pass = true;
                } else if (vika == 0 && katya != 0 && !pass) {
                    vika = i;
                    pass = true;
                }
            }

            // если все сели и подряд
            if (vanya != 0 && andrei != 0 && katya != 0 && vika != 0) {          
                if ((andrei - vanya == 1) && (katya - andrei == 1) && (vika - katya == 1)) {

                    double price; // считаем цену для каждого

                    // Ваня (студент)
                    price = bil;
                    if (vanya >= 10 && vanya <= 20) price = price * 1.05;
                    price = price * 0.85;
                    sum_bil += price;

                    // Андрей (без скидки)
                    price = bil;
                    if (andrei >= 10 && andrei <= 20) price = price * 1.05;
                    sum_bil += price;

                    // Катя (студент)
                    price = bil;
                    if (katya >= 10 && katya <= 20) price = price * 1.05;
                    price = price * 0.85;
                    sum_bil += price;

                    // Вика (студент)
                    price = bil;
                    if (vika >= 10 && vika <= 20) price = price * 1.05;
                    price = price * 0.85;
                    sum_bil += price;

                    // вывод номеров
                    System.out.println("Номера посадочных мест: с " + vika + " по " + vanya + " в обратном порядке.");
                    System.out.println("Общая стоимость: " + sum_bil);

                    break; // нашли места - выходим
                } else {
                    vanya = 0;
                    andrei = 0;
                    katya = 0;
                    vika = 0;
                }
            }
        }
    }
}