import java.util.Scanner;
import java.util.concurrent.ForkJoinPool;

public class Main {
    public static void main(String[] args) {
        /*Простое число — это число больше 1, которое делится только на 1 и на само себя.
        Например:
        Простые: 2, 3, 5, 7, 11, 13
        Не простые: 1, 4, 6, 8, 9, 10*/

        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите длину массива: ");
        int N = scanner.nextInt();


        int[] arr = new int[N];

        for(int i = 0; i < arr.length;i++){
            System.out.println("ВВедите знаениче массива " + (i + 1) + ": ");
            int value = scanner.nextInt();
            arr[i] = value;
        }

        boolean foundEven = false;

        for(int i = 0; i < arr.length; i++) {
            if (arr[i] % 2 == 1 || arr[i] == 2) {
                System.out.print(arr[i] + " ");
                foundEven = true;
            }
        }
        if (!foundEven){
            System.out.println("В массиве нет простых чисел!");
        }

    }
}
