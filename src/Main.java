import java.time.LocalDate;

public class Main {

    public static void printLeapYear(int year) {
        if (year % 4 == 0 && year % 100 != 0 || year % 400 == 0) {
            System.out.println(year + " високосный год");
        } else {
            System.out.println(year + " не високосный год");
        }
    }

    public static void choiceOfSystem(int operationSystem, int yearsOfDevice) {
        int currentYear = LocalDate.now().getYear();
        if (operationSystem == 0 && yearsOfDevice < currentYear) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (operationSystem == 1 && yearsOfDevice < currentYear) {
            System.out.println("Установите облегченную версию приложения для android по ссылке");
        } else if (operationSystem == 0 && yearsOfDevice >= currentYear) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if ((operationSystem == 1 && yearsOfDevice >= currentYear)) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
    }

    public static int daysForDelivery(int distance) {
        int day = 0;
        if (distance <= 20) {
            day = 1;
        } else if (distance > 20 && distance <= 60) {
            day = 2;
        } else if (distance > 60 && distance <= 100) {
            day = 3;
        } else {
            day = -1;
        }
        return day;
    }

    public static void main(String[] args) {
        //1 задание
        int year = 2025;
        printLeapYear(year);

        //задание 2
        int clientOS = 0;
        int clientDeviceYear=2025;
        choiceOfSystem(clientOS, clientDeviceYear);

        //3 задание
        int deliveryDistance = 15;
        int day = daysForDelivery(deliveryDistance);
        System.out.println("потребуется "+day+" дней для доставки");



    }
}


