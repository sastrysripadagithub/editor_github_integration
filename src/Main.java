import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");
//
//        Scanner sc = new Scanner(System.in);
//
//        // Take the array size from the user
//        System.out.println("Enter the size of the array: ");
//        int s = 0;
//        if (sc.hasNextInt()) {
//            s = sc.nextInt();
//        }
//        int[] arr = new int[s];
//
//        System.out.println(
//                "Enter the elements of the array: ");
//        for (int i = 0; i < s; i++) {
//            if (sc.hasNextInt()) {
//                arr[i] = sc.nextInt();
//            }
//        }

        int max = 0;
        int a = 42;
        int b = 11;
        int c = 8;

        if(a>b && a>c)
            max=a;
        else if (b>a && b>c) {
            max=b;
        } else
            max=c;
        System.out.println("Max is --: " + max);
    }
}