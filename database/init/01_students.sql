CREATE TABLE IF NOT EXISTS students (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    matrikelnummer VARCHAR(32) NOT NULL,
    name VARCHAR(120) NOT NULL
);

INSERT INTO students (matrikelnummer, name) VALUES
    ('s1234567', 'Max Mustermann'),
    ('s7654321', 'Erika Mustermann'),
    ('s1002003', 'Selim Example');
