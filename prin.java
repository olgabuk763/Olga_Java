import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        // ваш код здесь
        Scanner scr = new Scanner(System.in);
        int ch = scr.nextInt();
        if(ch>=(-43)&&ch<=29)
        {
            System.out.println("true");
        }
        else
        {
            System.out.println("false");
        }
    }
}
