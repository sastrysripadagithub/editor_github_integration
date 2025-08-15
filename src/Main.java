

public class Main {
    public static void main(String[] args) {
        System.out.println("Hello world!");

        int max = 0;
        int a = -4;
        int b = -11;
        int c = 8;

        if(a>b && a>c)
            max=a;
        else if (b>a && b>c) {
            max=b;
        } else
            max=c;
        System.out.println("Max Value found on  15-Aug-2025 is:: " + max);
    }
}