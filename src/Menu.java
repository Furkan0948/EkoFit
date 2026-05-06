import java.util.Scanner;

public class Menu {

    public static void menu() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- EKOFIT SPOR SALONU MENÜSÜ ---");
            System.out.println("1- Kalori Hesapla");
            System.out.println("2- Spor Önerisi Yap");
            System.out.println("3- Haftalık Spor Programı Öner");
            System.out.println("0- Çıkış");
            System.out.print("Seçiminizi yapın: ");
            int secim = scanner.nextInt();

            switch (secim) {
                case 1:
                    // Kullanıcıdan egzersiz süresi alalım
                    System.out.print("Egzersiz süresini (dakika): ");
                    int dakika = scanner.nextInt();

                    // Kullanıcıdan spor türü seçmesini isteyelim
                    String[] sporlar = {"Yürüyüş", "Koşu", "Bisiklet", "Yüzme", "Fonksiyonel Antrenman", "Kuvvet Antrenmanı", "HIIT"};
                    System.out.println("\n--- Spor Türünü Seçin ---");
                    for (int i = 0; i < sporlar.length; i++) {
                        System.out.println((i + 1) + "- " + sporlar[i]);
                    }

                    // Spor seçimini yapalım
                    int secimSpor;
                    do {
                        System.out.print("Seçiminiz (1-" + sporlar.length + "): ");
                        secimSpor = scanner.nextInt();
                    } while (secimSpor < 1 || secimSpor > sporlar.length);

                    // Öğrenci numarasını alalım
                    System.out.print("Öğrenci Numarası: ");
                    String ogr_no = scanner.next();

                    // Kalori hesapla metodunu çağır (Öğrenci numarasını da ekliyoruz)
                    int kalori = Hesaplamalar.kaloriHesapla(dakika, secimSpor, ogr_no);
                    System.out.println("Tahmini yakılan kalori: " + kalori);
                    break;

                case 2:
                    // Kullanıcıdan yakılan kalori alalım
                    System.out.print("Yaktığınız kaloriyi girin: ");
                    int girilenKalori = scanner.nextInt();
                    Hesaplamalar.sporOnerisiYap(girilenKalori);
                    break;

                case 3:
                    // Haftalık spor programını göster
                    Hesaplamalar.haftalikPlaniGoster();
                    break;

                case 0:
                    System.out.println("Ana menüye dönülüyor...\n");
                    return; // ana menüye dön
                default:
                    System.out.println("Geçersiz seçim. Lütfen tekrar deneyin.");
            }
        }
    }
}
