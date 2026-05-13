//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    // Task_1
    System.out.println("Task_1");
    int firstFriday = 3;
    for (int currentDay = 1; currentDay <= 31; currentDay++) {
        if (currentDay == firstFriday || (currentDay - firstFriday) % 7 == 0) {
            System.out.println("Сегодня пятница, " + currentDay + "-е число. Необходимо подготовить отчет.");
        }
    }

    // Task_2
    System.out.println("Task_2");
    System.out.println("ver.1_do_while");
    int startDistance = 0;
    int totalDistance = 42195;
    do {
        int remainingDistance = totalDistance - startDistance;
        System.out.println("Держитесь! Осталось " + remainingDistance + " метров");
        startDistance += 500;
    } while (startDistance < totalDistance);

    System.out.println("ver.2_for");
    int allDistance = 42195;
    for (int zeroDistance = 0; zeroDistance < allDistance; zeroDistance += 500) {
        int remainingDistance = allDistance - zeroDistance;
        System.out.println("Держитесь! Осталось " + remainingDistance + " метров");
    }

    // Task_3
    System.out.println("Task_3");
    System.out.println("ver.1_while");
    int budget = 500;
    int day = 1;
    int totalDays = 0;
    while (budget >= 100 || (day % 5 == 0 && budget > 0)) {
        if (day % 5 == 0) {
            System.out.println("День " + day + ": бесплатный день (каждый пятый)");
            totalDays++;
            day++;
            continue;
        }
        budget -= 100;
        System.out.println("День " + day + ": списано 100р, остаток бюджета: " + budget + "p");
        totalDays++;
        day++;
        if (budget < 100) {
            break;
        }
    }
    System.out.println("Итого: автомобиль можно оставить на " + totalDays + " дней.");

    System.out.println("ver.2_for");
    int money = 500;
    int allDays = 0;
    for (int parkingDay = 1; money >= 100 || (parkingDay % 5 == 0 && money > 0); parkingDay++) {
        if (parkingDay % 5 == 0) {
            System.out.println("День " + parkingDay + ": бесплатный день (каждый пятый)");
            allDays++;
            continue;
        }
        money -= 100;
        System.out.println("День " + parkingDay + ": списано 100p, остаток бюджета: " + money + "p");
        allDays++;
        if (money < 100) {
            break;
        }
    }
    System.out.println("Итого: автомобиль можно оставить на " + allDays + " дней.");

    // Task_4
    System.out.println("Task_4");
    int month = 0;
    double total = 0.0;
    while (true) {
        month++;
        total += 15000;
        if (month % 6 == 0) {
            double interest = total * 0.07;
            total += interest;
            System.out.printf("Месяц %d: +15000p + %.2fp (7%% процентов) → Итого: %.2fp%n",
                    month, interest, total);
        } else {
            System.out.printf("Месяц %d: +15000p → Итого: %.2fp%n", month, total);
        }
        if (total >= 12_000_000) {
            break;
        }
    }
    System.out.println("\nЦель достигнута!");
    System.out.println("Для накопления 12'000'000p потребуется " + month + " месяцев.");

    // Task_5
    System.out.println("Task_5");
    int charge = 20;
    int minute = 0;
    int overheats = 0;
    while (charge < 100 && overheats <= 3) {
        minute++;
        if (minute % 10 == 0) {
            overheats++;
            if (overheats > 3) {
                break;
            }
            System.out.println("Перегрев на " + minute + " минуте. Зарядка приостановлена на 2 минуты.");
            minute += 2;
            continue;
        }
        charge += 2;
        if (charge >= 100) {
            charge = 100;
            break;
        }
    }
    if (overheats > 3) {
        System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
    } else {
        System.out.println("Зарядка завершена. Полный заряд достигнут.");
    }
    System.out.println("Время зарядки составило " + minute + " минут.");
}
