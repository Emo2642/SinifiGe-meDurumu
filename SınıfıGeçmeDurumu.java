package Giris;

import java.util.Scanner;

public class SınıfıGeçmeDurumu {
    public static void main(String[] args) {
        int matNot,fizikNot,turkçeNot,muzikNot,kimyaNot;
        Scanner input = new Scanner(System.in);
        System.out.print("Matematik notunuzu giriniz: ");
        matNot = input.nextInt();
        System.out.print("Türkçe Notunuzu giriniz: ");
        turkçeNot = input.nextInt();
        System.out.print("Fizik notunuzu giriniz: ");
        fizikNot = input.nextInt();
        System.out.print("Kimya notunuzu giriniz: ");
        kimyaNot = input.nextInt();
        System.out.print("Müzik notunuzu giriniz: ");
        muzikNot = input.nextInt();
        // MAT 6  TÜR 4 FİZ 3 KİM 3 MÜZ 1 saat
        int matSaat,turkçeSaat,fizikSaat,kimyaSaat,muzikSaat,totalSaat;
        matSaat = 6;
        turkçeSaat=4;
        fizikSaat=3;
        kimyaSaat=3;
        muzikSaat=1;
        totalSaat=matSaat+turkçeSaat+fizikSaat+kimyaSaat+muzikSaat;
        double ortalama =((matNot*matSaat)+(turkçeNot*turkçeSaat)+(fizikNot*fizikSaat)+(kimyaNot*kimyaSaat)+(muzikNot*muzikSaat))/totalSaat;
         String durum=(ortalama>55) ? "geçtiniz" : "kaldınız";
        System.out.print("Ortalamanız; "+ ortalama+" "+durum);

    }
}
