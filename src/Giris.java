import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Giris {

    public static boolean girisYap(String ogr_no, String sifre) {
        Connection conn = DatabaseBaglantisi.connect(); // Veritabanı bağlantısı
        if (conn == null) {
            System.out.println("Bağlantı sağlanamadı. Lütfen veritabanı ayarlarını kontrol edin.");
            return false; // Eğer bağlantı sağlanamamışsa, işlemi sonlandır
        }

        String sql = "SELECT * FROM kullanicilar WHERE ogr_no = ? AND sifre = ?";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, ogr_no);
            pst.setString(2, sifre);

            ResultSet rs = pst.executeQuery();
            if (rs.next()) {
                System.out.println("Giriş başarılı!");
                return true;
            } else {
                System.out.println("Giriş başarısız. Öğrenci numarası veya şifre hatalı.");
                return false;
            }
        } catch (SQLException e) {
            System.out.println("Veritabanı hatası: " + e.getMessage());
            return false;
        }
    }
}
