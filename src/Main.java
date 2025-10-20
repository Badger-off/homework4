public class Main {
    public static void main(String[] args) {
        // задача 1
        byte clientOS = 1;
        if (clientOS == 0) {
            System.out.println("Установите версию приложения для iOS по ссылке");
        } else if (clientOS == 1) {
            System.out.println("Установите версию приложения для Android по ссылке");
        }
        // задача 2
        short clientDeviceYear = 2015;
        if (clientOS == 0 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для iOS по ссылке");
        } else if (clientOS == 0 && clientDeviceYear >= 2015) {
            System.out.println("Установите стандартную версию приложения для iOS по ссылке");
        }
        if (clientOS == 1 && clientDeviceYear < 2015) {
            System.out.println("Установите облегченную версию приложения для Android по ссылке");
        } else if (clientOS == 0 && clientDeviceYear >= 2015) {
            System.out.println("Установите стандартную версию приложения для Android по ссылке");
        }
        // задача 3
        short year = 2021;
        if (year % 4 == 0 && year > 1584 && (year % 100 != 0 || year % 400 == 0)) {
            System.out.println(year + " год является високосным");
        } else {
            System.out.println(year + " год не является високонсым");
        }
        // задача 4
        short deliveryDistance = 95;
        byte deliveryTime = 0;
        if (deliveryDistance < 20) {
            deliveryTime += 1;
        } else if (deliveryDistance >= 20 && deliveryDistance < 60) {
            deliveryTime += 2;
        } else if (deliveryDistance >= 60 && deliveryDistance < 100) {
            deliveryTime += 3;
        } else {
            System.out.println("Доставки нет");
        }
        if (deliveryTime > 0) {
            System.out.println("Потребуется дней: " + deliveryTime);
        }
        // задача 5
        byte monthNumber = 12;
        switch (monthNumber) {
            case 1:
                System.out.println("1-й месяц принадлежит к сезону зима");
                break;
            case 2:
                System.out.println("2-й месяц принадлежит к сезону зима");
                break;
            case 3:
                System.out.println("3-й месяц принадлежит к сезону весна");
                break;
            case 4:
                System.out.println("4-й месяц принадлежит к сезону весна");
                break;
            case 5:
                System.out.println("5-й месяц принадлежит к сезону весна");
                break;
            case 6:
                System.out.println("6-й месяц принадлежит к сезону лето");
                break;
            case 7:
                System.out.println("7-й месяц принадлежит к сезону лето");
                break;
            case 8:
                System.out.println("8-й месяц принадлежит к сезону лето");
                break;
            case 9:
                System.out.println("9-й месяц принадлежит к сезону осень");
                break;
            case 10:
                System.out.println("10-й месяц принадлежит к сезону осень");
                break;
            case 11:
                System.out.println("11-й месяц принадлежит к сезону осень");
                break;
            case 12:
                System.out.println("12-й месяц принадлежит к сезону зима");
                break;
            default:
                System.out.println("В году только 12 месяцев");
        }

    }
}
