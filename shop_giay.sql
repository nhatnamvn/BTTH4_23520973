-- phpMyAdmin SQL Dump
-- version 5.2.1
-- https://www.phpmyadmin.net/
--
-- Host: 127.0.0.1
-- Generation Time: Jun 14, 2026 at 11:07 AM
-- Server version: 10.4.32-MariaDB
-- PHP Version: 8.2.12

SET SQL_MODE = "NO_AUTO_VALUE_ON_ZERO";
START TRANSACTION;
SET time_zone = "+00:00";


/*!40101 SET @OLD_CHARACTER_SET_CLIENT=@@CHARACTER_SET_CLIENT */;
/*!40101 SET @OLD_CHARACTER_SET_RESULTS=@@CHARACTER_SET_RESULTS */;
/*!40101 SET @OLD_COLLATION_CONNECTION=@@COLLATION_CONNECTION */;
/*!40101 SET NAMES utf8mb4 */;

--
-- Database: `shop_giay`
--

-- --------------------------------------------------------

--
-- Table structure for table `product`
--

CREATE TABLE `product` (
  `id` int(11) NOT NULL,
  `name` varchar(255) NOT NULL,
  `price` double NOT NULL,
  `brand` varchar(100) NOT NULL,
  `description` text DEFAULT NULL,
  `image` varchar(255) NOT NULL
) ENGINE=InnoDB DEFAULT CHARSET=utf8mb4 COLLATE=utf8mb4_unicode_ci;

--
-- Dumping data for table `product`
--

INSERT INTO `product` (`id`, `name`, `price`, `brand`, `description`, `image`) VALUES
(1, '4DFWD PULSE SHOES', 160, 'Adidas', 'This product is excluded from all promotional discounts.', 'img1.png'),
(2, 'FORUM MID SHOES', 100, 'Adidas', 'Classic mid-top basketball style.', 'img2.png'),
(3, 'SUPERNOVA SHOES', 150, 'Adidas', 'NMD City Stock 2 series.', 'img3.png'),
(4, 'ADIDAS ORIGINALS', 160, 'Adidas', 'NMD City Stock 2.', 'img4.png'),
(5, 'ADIDAS NMD R1', 120, 'Adidas', 'Street style performance.', 'img5.png'),
(6, '4DFWD PULSE SHOES', 160, 'Adidas', 'Orange limited edition.', 'img6.png'),
(7, '4DFWD BLACK', 160, 'Adidas', 'All black performance.', 'img3.png'),
(8, 'FORUM MID WHITE', 100, 'Adidas', 'Classic white sneakers.', 'img2.png');

--
-- Indexes for dumped tables
--

--
-- Indexes for table `product`
--
ALTER TABLE `product`
  ADD PRIMARY KEY (`id`);

--
-- AUTO_INCREMENT for dumped tables
--

--
-- AUTO_INCREMENT for table `product`
--
ALTER TABLE `product`
  MODIFY `id` int(11) NOT NULL AUTO_INCREMENT, AUTO_INCREMENT=9;
COMMIT;

/*!40101 SET CHARACTER_SET_CLIENT=@OLD_CHARACTER_SET_CLIENT */;
/*!40101 SET CHARACTER_SET_RESULTS=@OLD_CHARACTER_SET_RESULTS */;
/*!40101 SET COLLATION_CONNECTION=@OLD_COLLATION_CONNECTION */;
