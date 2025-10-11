 public class kino1 {
    public static void main(String[] args) {
     //стоимость билетов
        int ticket2d;
        int ticket3d;
        int coast2d = 0;
        int coast3d = 0;
        //флаги
        boolean found2d = false;
        boolean found3d = false;
        //флаги - пойдет/не пойдет
        boolean vanya;
        boolean andrey;
        boolean katya;
        boolean vika;

        // перебор для 2д
        for (ticket2d = 200; ticket2d <= 1000; ticket2d += 27) {
            vika = true;
            vanya = false;

            // Андрей: 2D до 400
            if (ticket2d <= 400) {
                andrey = true;
            } else {
                andrey = false;
            }

            // Катя: > 300 после скидки
            if (ticket2d - ticket2d * 15 / 100 > 300) {
                katya = true;
            } else {
                katya = false;
            }

            if (vanya && andrey && katya && vika) {
                found2d = true;
                coast2d = ticket2d;
            }
        }

        // перебор для 3д
        for (ticket3d = 350; ticket3d <= 1000; ticket3d += 35) {
            andrey = false;
            vika = true;

            // Катя: > 300 после скидки
            if (ticket3d - ticket3d * 15 / 100 > 300) {
                katya = true;
            } else {
                katya = false;
            }

            // Ваня: <= 500 после скидки
            if (ticket3d - ticket3d * 15 / 100 <= 500) {
                vanya = true;
            } else {
                vanya = false;
            }

            if (vanya && andrey && katya && vika) {
                found3d = true;
                coast3d = ticket3d;
            }
        }

        if (found2d) {
            System.out.println("Ребята пойдут на 2D фильм, стоимость билета (для Андрея) - " + coast2d + ", стоимость со скидкой (для всех остальных) - " + (coast2d - coast2d * 15 / 100));
        } else if (found3d) {
            System.out.println("Ребята пойдут на 3D фильм, стоимость билета (для Андрея) - " + coast3d + ", стоимость со скидкой (для всех остальных) - " + (coast3d - coast3d * 15 / 100));
        } else {
            System.out.println("Подходящего билета нет");
        }
    }
}
