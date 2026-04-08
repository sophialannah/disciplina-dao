CREATE DATABASE IF NOT EXISTS disciplinadb;

USE disciplinadb;

CREATE TABLE IF NOT EXISTS disciplina (
    idDisciplina INT PRIMARY KEY AUTO_INCREMENT,
    nomedisciplina VARCHAR(60) NOT NULL,
    cargahoraria INT NOT NULL
);
