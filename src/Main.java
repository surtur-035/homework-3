
public class Main {
    public static void main(String[] args) {

        System.out.println("Задание 1");
        byte protonNum = 25;
        short neutronNum = 25000;
        int atomNum = 320000;
        long moleculeNum = 100000000;
        float apple = 5.75f;
        double peach = 5.75555554;
        System.out.println("Значение переменной protonNum с типом byte равно " + protonNum);
        System.out.println("Значение переменной neutronNum с типом short равно " + neutronNum);
        System.out.println("Значение переменной atomNum с типом int равно " + atomNum);
        System.out.println("Значение переменной moleculeNum с типом long равно " + moleculeNum);
        System.out.println("Значение переменной apple с типом float равно " + apple);
        System.out.println("Значение переменной peach с типом double равно " + peach);

        System.out.println("Задание 2");
        float temperature = 27.12f;
        long thingsToDo = 987678965549L;
        float radius = 2.786f;
        short gamesToPlay = 569;
        short creditScore = -159;
        short payCheck = 27897;
        byte iqScore = 67;
        System.out.println("Значение переменной temperature с типом float равно " + temperature);
        System.out.println("Значение переменной radius с типом long равно " + thingsToDo);
        System.out.println("Значение переменной thingsToDo с типом float равно " + radius);
        System.out.println("Значение переменной gamesToPlay с типом short равно " + gamesToPlay);
        System.out.println("Значение переменной creditScore с типом short равно " + creditScore);
        System.out.println("Значение переменной payCheck с типом short равно " + payCheck);
        System.out.println("Значение переменной iqScore с типом byte равно " + iqScore);

        System.out.println("Задание 3");
        byte firstClass = 23;
        byte secondClass = 27;
        byte thirdClass = 30;
        short paper = 480;
        int papersOnStudent = paper / (firstClass + secondClass + thirdClass);
        System.out.println("На каждого ученика расчитано " + papersOnStudent + " листов бумаги");

        System.out.println("Задание 4");
        byte bottlesPerTwoMinutes = 16;
        int bottlesPerTwentyMinutes = bottlesPerTwoMinutes * 10;
        int bottlesPerDay = bottlesPerTwentyMinutes * 72;
        int bottlesPerThreeDays = bottlesPerDay * 3;
        int bottlesPerMonth = bottlesPerThreeDays * 10;
        System.out.println("За 2 минуты машина произвела " + bottlesPerTwoMinutes + " штук бутылок");
        System.out.println("За 20 минут машина произвела " + bottlesPerTwentyMinutes + " штук бутылок");
        System.out.println("За день машина произвела " + bottlesPerDay + " штук бутылок");
        System.out.println("За 3 дня машина произвела " + bottlesPerThreeDays + " штук бутылок");
        System.out.println("За месяц машина произвела " + bottlesPerMonth + " штук бутылок");

        System.out.println("Задание 5");
        byte sumPaintCans = 120;
        byte whiteCans = 2;
        byte brownCans = 4;
        int classes = sumPaintCans / 6;
        int sumWhiteCans = whiteCans * classes;
        int sumBrownCans = brownCans * classes;
        System.out.println("В школе, где " + classes + " классов, нужно " + sumWhiteCans + " банок белой краски и " + sumBrownCans + " банок коричневой краски");

        System.out.println("Задание 6");
        byte bananaWeight = 80;
        byte milkWeight = 105;
        byte iceCreamWeight = 100;
        byte eggWeight = 70;
        int breakfastInGrams = (bananaWeight * 5) + (milkWeight * 2) + (iceCreamWeight * 2) + (eggWeight * 4);
        float breakFastInKilograms = breakfastInGrams / 1000f;
        System.out.println("Вес завтрака в граммах: " + breakfastInGrams);
        System.out.println("Вес завтрака в килограммах: " + breakFastInKilograms);

        System.out.println("Задание 7");
        byte weightToLoss = 7;
        short lightWeightLossPerDay = 250;
        int lightLossDayCount = (weightToLoss * 1000) / lightWeightLossPerDay;
        int hardWeightLossPerDay = 500;
        int hardLossDayCount = (weightToLoss * 1000) / hardWeightLossPerDay;
        int averageLossDayCount = (weightToLoss * 1000) / ((lightWeightLossPerDay + hardWeightLossPerDay) / 2);
        System.out.println("При потере "+ lightWeightLossPerDay +" грамм в день, потребуется " + lightLossDayCount + " дней, для похудения на 7 килограмм");
        System.out.println("При потере "+ hardWeightLossPerDay +" грамм в день, потребуется " + hardLossDayCount + " дней, для похудения на 7 килограмм");
        System.out.println("В среднем потребуется потребуется " + averageLossDayCount + " дней, для похудения на 7 килограмм");

        System.out.println("Задание 8");
        int mashaPayCheckNow = 67760;
        int denisPayCheckNow = 83690;
        int christinaPayCheckNow = 76230;
        int mashaPayCheckThen = (mashaPayCheckNow / 100) * 10 + mashaPayCheckNow;
        int denisPayCheckThen = (denisPayCheckNow / 100) * 10 + denisPayCheckNow;
        int christinaPayCheckThen = (christinaPayCheckNow / 100) * 10 + christinaPayCheckNow;
        int mashaYearlyIncome = (mashaPayCheckThen * 12) - (mashaPayCheckNow * 12);
        int denisYearlyIncome = (denisPayCheckThen * 12) - (denisPayCheckNow * 12);
        int christinaYearlyIncome = (christinaPayCheckThen * 12) - (christinaPayCheckNow * 12);
        System.out.println("Маша теперь получает "+ mashaPayCheckThen +" рублей. Годовой доход вырос на "+ mashaYearlyIncome +" рублей");
        System.out.println("Денис теперь получает "+ denisPayCheckThen +" рублей. Годовой доход вырос на "+ denisYearlyIncome +" рублей");
        System.out.println("Кристина теперь получает "+ christinaPayCheckThen +" рублей. Годовой доход вырос на "+ christinaYearlyIncome  +" рублей");

    }
}