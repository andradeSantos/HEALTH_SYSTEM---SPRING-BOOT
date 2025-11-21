CREATE TABLE pacient(
    id_pacient BIGINT(20) NOT NULL AUTO_INCREMENT PRIMARY KEY ,
    pacient_name VARCHAR(100) NOT NULL,
    pacient_gender CHAR(1) NOT NULL,
    pacient_birthday DATE NOT NULL,
    pacient_contact CHAR(11) NOT NULL,
    pacient_address VARCHAR(100) NOT NULL,
    paciente_historic VARCHAR(MAX) NOT NULL);