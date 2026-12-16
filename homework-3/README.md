# Задание 2
## Обязательно к выполнению:
* SQL, Hibernate
* Разработать консольное приложение(user-service) на Java, использующее Hibernate для взаимодействия с PostgreSQL, без использования Spring. 
* Приложение должно поддерживать базовые операции CRUD (Create, Read, Update, Delete) над сущностью User.
## Требования:
* Использовать Hibernate в качестве ORM.
* База данных — PostgreSQL.
* Настроить Hibernate без Spring, используя hibernate.cfg.xml или properties-файл.
* Реализовать CRUD-операции для сущности User (создание, чтение, обновление, удаление), которая состоит из полей: id, name, email, age, created_at.
* Использовать консольный интерфейс для взаимодействия с пользователем.
* Использовать Maven для управления зависимостями.
* Настроить логирование.
* Настроить транзакционность для операций с базой данных.
* Использовать DAO-паттерн для отделения логики работы с БД.
* Обработать возможные исключения, связанные с Hibernate и PostgreSQL

# Выполнено
## Технологии
- Java 21
- Maven
- Hibernate ORM
- PostgreSQL
- Log4j2

## Возможности
- Создание пользователя
- Поиск пользователя по ID
- Просмотр всех пользователей
- Обновление данных пользователя
- Удаление пользователя
- Валидация пользовательского ввода
- Логирование событий и ошибок

## Структура проекта

- `entity` — сущность `User`
- `dao` — интерфейс DAO и реализация операций с базой данных
- `config` — настройка Hibernate
- `validation` — проверка данных
- `Main` — точка входа и консольный интерфейс

## Чтобы запустить и проверить

1. Установите PostgreSQL и создайте базу данных `user_service`.
2. Создайте файл `hibernate-local.cfg.xml` со следующим содержимым:
```
<?xml version="1.0" encoding="UTF-8"?>
<!DOCTYPE hibernate-configuration PUBLIC
        "-//Hibernate/Hibernate Configuration DTD 3.0//EN"
        "https://hibernate.org/dtd/hibernate-configuration-3.0.dtd">
<hibernate-configuration>
    <session-factory>
        <property name="hibernate.connection.username">USERNAME</property>
        <property name="hibernate.connection.password">PASSWORD</property>
    </session-factory>
</hibernate-configuration>
```
3. Замените USERNAME и PASSWORD на свои имя пользователя и пароль.
4. Не забудьте добавить `hibernate-local.cfg.xml` в .gitignore и убедитесь, что файл не попадает в Git.
5. Общие настройки Hibernate указаны в `hibernate.cfg.xml`.

## Логирование
Log4j2 выводит сообщения приложения в консоль и записывает их в `logs/user-service.log`.
