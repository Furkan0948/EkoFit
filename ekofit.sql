-- --------------------------------------------------------
-- Sunucu:                       127.0.0.1
-- Sunucu versiyonu:             5.5.52-MariaDB - mariadb.org binary distribution
-- Sunucu İşletim Sistemi:       Win64
-- HeidiSQL Sürüm:               9.3.0.4984
-- --------------------------------------------------------

/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET NAMES utf8mb4 */;
/*!40014 SET @OLD_FOREIGN_KEY_CHECKS=@@FOREIGN_KEY_CHECKS, FOREIGN_KEY_CHECKS=0 */;
/*!40101 SET @OLD_SQL_MODE=@@SQL_MODE, SQL_MODE='NO_AUTO_VALUE_ON_ZERO' */;

-- ekofit için veritabanı yapısı dökülüyor
CREATE DATABASE IF NOT EXISTS `ekofit` /*!40100 DEFAULT CHARACTER SET utf8 */;
USE `ekofit`;


-- tablo yapısı dökülüyor ekofit.kullanicilar
CREATE TABLE IF NOT EXISTS `kullanicilar` (
  `id` int(11) NOT NULL AUTO_INCREMENT,
  `isim` varchar(50) DEFAULT NULL,
  `ogr_no` varchar(20) DEFAULT NULL,
  `sifre` varchar(50) DEFAULT NULL,
  `kalori` int(11) DEFAULT '0',
  PRIMARY KEY (`id`),
  UNIQUE KEY `ogr_no` (`ogr_no`)
) ENGINE=InnoDB AUTO_INCREMENT=4 DEFAULT CHARSET=utf8;

-- ekofit.kullanicilar: ~3 rows (yaklaşık) tablosu için veriler indiriliyor
/*!40000 ALTER TABLE `kullanicilar` DISABLE KEYS */;
INSERT INTO `kullanicilar` (`id`, `isim`, `ogr_no`, `sifre`, `kalori`) VALUES
	(1, 'Furkan', '20212452020', '123', 0),
	(2, 'Mert', '123', '123', 120),
	(3, 'Figen', '139', '139', 0);
/*!40000 ALTER TABLE `kullanicilar` ENABLE KEYS */;
/*!40101 SET SQL_MODE=IFNULL(@OLD_SQL_MODE, '') */;
/*!40014 SET FOREIGN_KEY_CHECKS=IF(@OLD_FOREIGN_KEY_CHECKS IS NULL, 1, @OLD_FOREIGN_KEY_CHECKS) */;
/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
