USE baitap8;

-- Tắt kiểm tra khóa ngoại tạm thời để truncate sạch các bảng khi chạy lại seed
SET FOREIGN_KEY_CHECKS = 0;
TRUNCATE TABLE product_images;
TRUNCATE TABLE products;
TRUNCATE TABLE categories;
SET FOREIGN_KEY_CHECKS = 1;

-- 0. Dữ liệu mẫu bảng categories (4 danh mục)
INSERT INTO categories (category_id, category_name, icon) VALUES
(1, 'Laptop', NULL),
(2, 'Phụ kiện', NULL),
(3, 'Điện thoại', NULL),
(4, 'Âm thanh & Màn hình', NULL);

-- 1. Dữ liệu mẫu bảng products (12 sản phẩm)
INSERT INTO products (id, name, price, quantity, description, created_at, category_id) VALUES
(1, 'Laptop Dell Inspiron 15 3520', 15490000.00, 12, 'Laptop văn phòng Intel Core i5 thế hệ 12, RAM 16GB, SSD 512GB, màn hình 15.6 inch Full HD 120Hz.', NOW(), 1),
(2, 'Laptop MacBook Air M2 13 inch', 24990000.00, 8, 'MacBook Air chip Apple M2, RAM 8GB, SSD 256GB, thiết kế mỏng nhẹ vỏ nhôm nguyên khối.', NOW(), 1),
(3, 'Laptop ASUS ROG Strix G16', 32990000.00, 5, 'Laptop gaming Intel Core i7-13650HX, RTX 4060 8GB, màn hình 165Hz chuyên game và đồ họa.', NOW(), 1),
(4, 'Chuột không dây Logitech MX Master 3S', 2290000.00, 30, 'Chuột công thái học cao cấp, cảm biến 8000 DPI, cuộn MagSpeed siêu êm, kết nối đa thiết bị.', NOW(), 2),
(5, 'Bàn phím cơ Keychron K2 V2', 1890000.00, 20, 'Bàn phím cơ không dây 75%, hỗ trợ Windows và macOS, đèn nền RGB, switch Gateron Brown.', NOW(), 2),
(6, 'Màn hình LG UltraGear 27 inch 2K', 7490000.00, 10, 'Màn hình gaming tấm nền IPS QHD (2560x1440), tần số quét 165Hz, thời gian phản hồi 1ms.', NOW(), 4),
(7, 'Tai nghe Sony WH-1000XM5', 6990000.00, 15, 'Tai nghe chụp tai chống ồn chủ động hàng đầu, thời lượng pin lên đến 30 giờ.', NOW(), 4),
(8, 'Điện thoại iPhone 15 Pro Max 256GB', 29490000.00, 14, 'Chip A17 Pro mạnh mẽ, khung viền Titan, camera zoom quang 5x sắc nét.', NOW(), 3),
(9, 'Điện thoại Samsung Galaxy S24 Ultra', 27990000.00, 11, 'Màn hình Dynamic AMOLED 2X 6.8 inch, tích hợp bút S Pen và Galaxy AI thông minh.', NOW(), 3),
(10, 'Ổ cứng SSD Samsung 990 Pro 1TB', 2650000.00, 25, 'SSD NVMe PCIe Gen 4.0 tốc độ đọc lên đến 7450 MB/s, phù hợp nâng cấp PC và laptop.', NOW(), 2),
(11, 'Loa Bluetooth JBL Charge 5', 3490000.00, 18, 'Loa di động chống nước IP67, âm bass mạnh mẽ, pin 20 giờ kiêm sạc dự phòng.', NOW(), 4),
(12, 'Giá đỡ Laptop nhôm gấp gọn', 350000.00, 50, 'Giá đỡ hợp kim nhôm tản nhiệt tốt, điều chỉnh 6 mức độ cao giúp chống mỏi cổ vai gáy.', NOW(), 2);

-- 2. Dữ liệu mẫu bảng product_images (12 ảnh chính + 6 ảnh chi tiết = 18 ảnh trong uploads/products/)
INSERT INTO product_images (product_id, image_url, is_primary, display_order, created_at) VALUES
(1, 'dell-inspiron-3520.png', b'1', 0, NOW()),
(1, 'dell-inspiron-3520-detail.svg', b'0', 1, NOW()),
(2, 'macbook-air-m2.png', b'1', 0, NOW()),
(2, 'macbook-air-m2-detail.svg', b'0', 1, NOW()),
(3, 'asus-rog-strix-g16.png', b'1', 0, NOW()),
(3, 'asus-rog-strix-g16-detail.svg', b'0', 1, NOW()),
(4, 'logitech-mx-master-3s.png', b'1', 0, NOW()),
(5, 'keychron-k2-v2.png', b'1', 0, NOW()),
(6, 'lg-ultragear-27.png', b'1', 0, NOW()),
(7, 'sony-wh-1000xm5.png', b'1', 0, NOW()),
(7, 'sony-wh-1000xm5-detail.svg', b'0', 1, NOW()),
(8, 'iphone-15-pro-max.png', b'1', 0, NOW()),
(8, 'iphone-15-pro-max-detail.svg', b'0', 1, NOW()),
(9, 'galaxy-s24-ultra.png', b'1', 0, NOW()),
(9, 'galaxy-s24-ultra-detail.svg', b'0', 1, NOW()),
(10, 'samsung-990-pro-1tb.png', b'1', 0, NOW()),
(11, 'jbl-charge-5.png', b'1', 0, NOW()),
(12, 'gia-do-laptop-nhom.png', b'1', 0, NOW());
