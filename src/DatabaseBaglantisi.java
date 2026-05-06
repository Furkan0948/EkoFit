import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatabaseBaglantisi {
    public static Connection connect() {
        Connection conn = null;
        try {
            String url = "jdbc:mysql://127.0.0.1:3306/ekofit"; // Veritabanı adı
            String user = "root";
            String password = "123";
            //Asla bağlantı yapamıyorum. Bilgileri doğru girdim hatta lib kısmına jar dosyası ekledim.
            //Ama asla bağlanmıyor. Onun dışında tüm kodları deneye deneye chat gpt üzerinden kontrol ettirdim.
            //MariaDB ile denedim ancak asla bağlanmıyor.

            conn = DriverManager.getConnection(url, user, password);
            System.out.println("Bağlantı başarılı!");
        } catch (SQLException e) {
            System.out.println("Bağlantı hatası: " + e.getMessage());
        }
        return conn;
    }
}
