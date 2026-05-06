import java.util.Scanner;

public class AnaMenu {

    public static void anaMenu() {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("Ana Menü");
            System.out.println("1- Giriş Yap");
            System.out.println("2- Üye Ol");
            System.out.println("0- Çıkış");
            System.out.print("Seçiminizi yapın: ");
            int secim = scanner.nextInt();
            scanner.nextLine();

            if (secim == 1) {
                System.out.print("Öğrenci Numarası: ");
                String ogr_no = scanner.nextLine();
                System.out.print("Şifre: ");
                String sifre = scanner.nextLine();

                //sonucu kontrol
                boolean girisBasarili = Giris.girisYap(ogr_no, sifre);
                if (girisBasarili) {
                    Menu.menu(); //başarılıysa menüye git
                }

            } else if (secim == 2) {
                System.out.print("İsim: ");
                String isim = scanner.nextLine();
                System.out.print("Öğrenci Numarası: ");
                String ogr_no = scanner.nextLine();
                System.out.print("Şifre: ");
                String sifre = scanner.nextLine();
                Yenikayit.uyeOl(isim, ogr_no, sifre); // Üye ol fonksiyonu
            } else if (secim == 0) {
                System.out.println("Çıkılıyor...");
                break;
            } else {
                System.out.println("Geçersiz seçim. Lütfen tekrar deneyin.");
            }
        }

        scanner.close();
    }

    public static void main(String[] args) {
        anaMenu();
    }
}
