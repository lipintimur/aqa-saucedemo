# AQA Saucedemo — Тестовое задание

Проект автоматизации тестирования логина на сайте [SauceDemo](https://www.saucedemo.com/) с использованием Java, Selenium и JUnit 5.

---

## Структура проекта

- **base/** — базовый класс `BaseTest` с настройкой WebDriver
- **pages/** — Page Object Model для страниц (`LoginPage`, `InventoryPage`)
- **tests/** — тесты логина (5 сценариев)
- **pom.xml** — зависимости и сборка Maven

---

## Сценарии тестов

1. **Успешный логин** — `standard_user / secret_sauce`
2. **Неверный пароль** — проверка ошибки
3. **Заблокированный пользователь** — `locked_out_user`
4. **Пустые поля** — проверка обязательных полей
5. **Performance glitch user** — `performance_glitch_user` (проверка задержки)

---

## Как запустить тесты

1. Склонировать репозиторий:

```bash
git clone <ссылка-на-твой-репозиторий>
cd aqa-saucedemo
mvn clean test
