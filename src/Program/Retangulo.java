package Program;


import Entity.Dadoos;

import java.util.Locale;
import java.util.Scanner;

public class Retangulo {
    public static void main(String[] args) {
        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);
        Dadoos dadoos = new Dadoos();

        System.out.println("Enter rectangle width and height:");
        dadoos.height = sc.nextDouble();
        dadoos.width = sc.nextDouble();
        System.out.print(dadoos);

        sc.close();

    }
}
