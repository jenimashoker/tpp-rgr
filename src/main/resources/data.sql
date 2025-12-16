-- Таблиця користувачів
CREATE TABLE IF NOT EXISTS users (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role VARCHAR(20) NOT NULL
);

-- Очистка таблиць перед запуском (для тестів)
DELETE FROM users;
DROP TABLE IF EXISTS student; -- Видаляємо стару, якщо є
DELETE FROM players;

-- Таблиця Гравців (Варіант УПЛ)
CREATE TABLE IF NOT EXISTS players (
    id SERIAL PRIMARY KEY,
    club VARCHAR(100) NOT NULL,      -- Корінь (Клуб)
    position VARCHAR(50) NOT NULL,   -- 1 рівень (Амплуа)
    name VARCHAR(50) NOT NULL,       -- 2 рівень (Ім'я)
    last_name VARCHAR(50) NOT NULL   -- 2 рівень (Прізвище)
);

-- Користувачі (паролі в Base64: 'admin' та 'user')
INSERT INTO users (username, password, role) VALUES ('admin', 'YWRtaW4=', 'ADMIN');
INSERT INTO users (username, password, role) VALUES ('user', 'dXNlcg==', 'USER');

-- Тестові дані (Футболісти)
INSERT INTO players (club, position, name, last_name) VALUES ('Dynamo Kyiv', 'Goalkeeper', 'Georgiy', 'Bushchan');
INSERT INTO players (club, position, name, last_name) VALUES ('Dynamo Kyiv', 'Forward', 'Vladyslav', 'Vanat');
INSERT INTO players (club, position, name, last_name) VALUES ('Shakhtar', 'Midfielder', 'Georgiy', 'Sudakov');
INSERT INTO players (club, position, name, last_name) VALUES ('Polissya', 'Defender', 'Bohdan', 'Mykhaylichenko');