
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class Yenikayit {

    public static void uyeOl(String isim, String ogr_no, String sifre) {
        Connection conn = DatabaseBaglantisi.connect();
        String sql = "INSERT INTO kullanicilar (isim, ogr_no, sifre) VALUES (?, ?, ?)";

        try (PreparedStatement pst = conn.prepareStatement(sql)) {
            pst.setString(1, isim);
            pst.setString(2, ogr_no);
            pst.setString(3, sifre);

            int rowsAffected = pst.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Üye olma işlemi başarılı.");
            } else {
                System.out.println("Üye olma işlemi başarısız.");
            }
        } catch (SQLException e) {
            System.out.println("Veritabanı hatası: " + e.getMessage());
        }
    }
}
