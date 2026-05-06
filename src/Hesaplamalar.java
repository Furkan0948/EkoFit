import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.Random;

public class Hesaplamalar {

    public static int kaloriHesapla(int dakika, int secim, String ogr_no) {
        // Her spor türünün katsayıları
        double[] katsayilar = {3.5, 7.0, 6.0, 5.5, 6.5, 5.0, 8.0}; // Katsayılar: 1. Yürüyüş, 2. Koşu, vs.

        // Geçersiz seçim kontrolü
        if (secim < 1 || secim > katsayilar.length) {
            System.out.println("Geçersiz seçim!");
            return 0; // Geçersiz seçim durumunda 0 döner
        }

        // Seçilen spor türüne göre kalori hesaplamasını yapıyoruz
        double kalori = katsayilar[secim - 1] * dakika;

        // Hesaplanan kaloriyi veritabanına kaydetme
        kaydetKalori(ogr_no, (int) kalori);

        // Hesaplanan kaloriyi döndürüyoruz
        return (int) kalori;
    }

    // Kalori bilgisini veritabanına kaydetme metodu
    private static void kaydetKalori(String ogr_no, int kalori) {
        // Veritabanı bağlantısını al
        Connection conn = DatabaseBaglantisi.connect();

        // Bağlantı yoksa, hata mesajı göster ve çık
        if (conn == null) {
            System.out.println("Bağlantı sağlanamadı. Lütfen veritabanı ayarlarını kontrol edin.");
            return;
        }

        // Kalori verisini güncellemek için SQL sorgusu
        String sql = "UPDATE kullanicilar SET kalori = ? WHERE ogr_no = ?";

        // PreparedStatement kullanarak sorguyu hazırlıyoruz
        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setInt(1, kalori); // Hesaplanan kaloriyi ayarlıyoruz
            pst.setString(2, ogr_no); // Öğrenci numarasını ayarlıyoruz
            pst.executeUpdate(); // Veritabanına kaydetme işlemi
            System.out.println("Kalori verisi başarıyla güncellendi.");
        } catch (SQLException e) {
            System.out.println("Veritabanı hatası: " + e.getMessage());
        }
    }

    // Spor önerisi yapma metodunu değiştirmedik, aynı şekilde kalabilir
    public static void sporOnerisiYap(int kalori) {
        if (kalori <= 100) {
            System.out.println("Önerilen spor: Yürüyüş");
        } else if (kalori <= 200) {
            System.out.println("Önerilen spor: Koşu");
        } else if (kalori <= 300) {
            System.out.println("Önerilen spor: Bisiklet");
        } else if (kalori <= 400) {
            System.out.println("Önerilen spor: Yüzme");
        } else if (kalori <= 500) {
            System.out.println("Önerilen spor: Fonksiyonel Antrenman");
        } else if (kalori <= 600) {
            System.out.println("Önerilen spor: Kuvvet Antrenmanı");
        } else {
            System.out.println("Önerilen spor: HIIT");
        }
    }

    // Haftalık spor programı önerisi yapma
    public static void haftalikPlaniGoster() {
        String[] gunler = {"Pazartesi", "Salı", "Çarşamba", "Perşembe", "Cuma", "Cumartesi", "Pazar"};
        String[] sporlar = {"Yürüyüş", "Koşu", "Bisiklet", "Yüzme", "Fonksiyonel Antrenman", "Kuvvet Antrenmanı", "HIIT"};

        Random rand = new Random();
        for (int i = 0; i < 7; i++) {
            int index = rand.nextInt(sporlar.length);
            System.out.println(gunler[i] + " ➤ " + sporlar[index]);
        }
    }
}
