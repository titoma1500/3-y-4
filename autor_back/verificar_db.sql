-- Ejecuta esto en MySQL para verificar/crear las tablas

USE soa;

-- Crear tabla autor si no existe
CREATE TABLE IF NOT EXISTS autor (
    id VARCHAR(50) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL
);

-- Crear tabla libro si no existe
CREATE TABLE IF NOT EXISTS libro (
    id VARCHAR(50) PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    id_autor VARCHAR(50) NOT NULL,
    FOREIGN KEY (id_autor) REFERENCES autor(id) ON DELETE CASCADE
);

-- Verificar datos
SELECT * FROM autor;
SELECT * FROM libro;
