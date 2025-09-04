package yenipabka;

import java.util.Scanner;

public class EdedinYoxlanmasi {

    public static void main(String[] args) {


        Scanner sc = new Scanner(System.in);
        System.out.println("Ededi Daxil Edin");
        int eded = sc.nextInt();

        if (eded > 0) {
            System.out.println("Ədəd müsbətdir");

        } else if (eded < 0) {
            System.out.println("Ədəd mənfidir");

        } else {
            System.out.println("Ədəd sıfırdır");
        }
    }
}