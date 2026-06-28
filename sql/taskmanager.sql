-- ============================================
-- DATABASE: taskmanager
-- ============================================
CREATE DATABASE IF NOT EXISTS taskmanager;
USE taskmanager;

-- Tabel mahasiswa (untuk login)
CREATE TABLE IF NOT EXISTS mahasiswa (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nama VARCHAR(100) NOT NULL,
    nim  VARCHAR(20)  NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL
);

-- Tabel tugas
CREATE TABLE IF NOT EXISTS tugas (
    id        INT AUTO_INCREMENT PRIMARY KEY,
    judul     VARCHAR(200) NOT NULL,
    deadline  VARCHAR(50)  NOT NULL,
    prioritas VARCHAR(20)  NOT NULL,
    status    VARCHAR(30)  NOT NULL,
    nim_mahasiswa VARCHAR(20),
    FOREIGN KEY (nim_mahasiswa) REFERENCES mahasiswa(nim)
);

-- Data dummy untuk login (password: "mahasiswa123")
INSERT INTO mahasiswa (nama, nim, password) VALUES
('Budi Santoso',  '2021001', 'mahasiswa123'),
('Sari Dewi',     '2021002', 'mahasiswa123'),
('Ahmad Fauzi',   '2021003', 'mahasiswa123');
