//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
        // to see how IntelliJ IDEA suggests fixing it.
        //Задание 1//
        System.out.println(" ");
        System.out.println("Задание 1!");
        int [] inputArray1 = {10000, 15000, 8000, 5000, 12000};
        int [] outputArray1 = new int [4];
        int sum1 = 0;
        int maxSum1 =0;
        int minSum1 = 10000000;
        int meanSum1 = 0;
        for (int payment : inputArray1) {
            sum1 = sum1 + payment;
            meanSum1 = sum1 / inputArray1.length;
            if (payment > maxSum1) {
                maxSum1 = payment;
            } else if (payment < minSum1) {
                minSum1 = payment;

            }
        }
        outputArray1[0] = sum1;
        outputArray1[1] = maxSum1;
        outputArray1[2] = minSum1;
        outputArray1[3] = meanSum1;

        System.out.println("Входной массив:");
        for (int payment : inputArray1) {
            System.out.print( payment + "; ");
            System.out.println(" ");
        }
        System.out.println("Выходной массив:");
        for (int payment : outputArray1) {
            System.out.print( payment + "; ");
            System.out.println(" ");
        }


        //Задание 2//
        System.out.println(" ");
        System.out.println("Задание 2!");
        int [] inputArray2 = {90_000, 100_000, 80_000, 120_000, 110_000};
        int [] outputArray2 = new int [5];
        double percent = 0.13;
        for (int i = 0; i < inputArray2.length; i++) {
            outputArray2[i] = (int) (inputArray2[i] * percent);
        }
        System.out.println("Входной массив:");
        for (int payment : inputArray2) {
            System.out.print( payment + "; ");
            System.out.println(" ");
        }
        System.out.println("Выходной массив:");
        for (int payment1 : outputArray2) {
            System.out.print(payment1 + "; ");
            System.out.println(" ");
        }



        //Задание 3//
        System.out.println(" ");
        System.out.println("Задание 3!");
        int [] inputArray3 = {5_500, 4_000, 3_000, 8_000, 12_000};
        boolean [] outputArray3 = new boolean [5];
        boolean bigPayment = true;
        int maxPaymant = 5_000;
        for (int i = 0; i < inputArray3.length; i++) {
            if ( inputArray3[i] >= maxPaymant) {
                outputArray3[i] = true;
            } else {
                outputArray3[i] = false;
            }
        }
        System.out.println("Входной массив:");
        for (int payment : inputArray3) {
            System.out.print(payment + "; ");
            System.out.println(" ");
        }
        System.out.println("Выходной массив:");
        for (boolean i : outputArray3) {
            System.out.print(i + "; ");
            System.out.println(" ");
        }

        //Задание 4//
        System.out.println(" ");
        System.out.println("Задание 4!");
        int [] inputArray4 = {2000, 3000, 4000, -5000, 6000};
        boolean [] outputArray4 = new boolean[1];
        boolean noDebt = true;
        for (int i : inputArray4) {
            if (i < 0) {
                noDebt = false;
                break;
            }
        }
        outputArray4[0] = noDebt;

        System.out.println("Входной массив:");
        for (int payment : inputArray4) {
            System.out.print(payment + "; ");
            System.out.println(" ");
        }
        System.out.println("Выходной массив:");
        for (boolean i : outputArray4) {
            System.out.print(i + "; ");
            System.out.println(" ");

            if (outputArray4[0]) {
                System.out.println("У клиента нет просрочек");
            } else {
                System.out.println("У клиента есть просрочки");
            }
        }

        //Задание 5//
        System.out.println(" ");
        System.out.println("Задание 5!");
        int [] inputArray5 = {20000, 30000, 40000, -50000, 60000};
        int [] outputArray5 = new int[1];
        int profitMonth = 0;
        for (int profit : inputArray5) {
            if (profit > 0) {
                profitMonth = profitMonth + 1;
            }
        }
        outputArray5[0] = profitMonth;
        System.out.println("Входной массив:");
        for (int profit : inputArray5) {
            System.out.print(profit + "; ");
            System.out.println(" ");
        }
        System.out.println("Выходной массив:");
        for (int i : outputArray5) {
            System.out.print(i + "; ");
            System.out.println(" ");
        }








    }
}