# Лабораторная работа 2

Решения на Java 17 и параметризованные тесты на JUnit 5. Для сборки и запуска тестов нужен Maven.

- [Решения и пример сортировки](src/main/java/lab2/Lab2.java)
- [Калькулятор](src/main/java/lab2/Calculator.java)
- [Тесты](src/test/java/lab2/Lab2Test.java)

Открой папку с `pom.xml` и выполни в терминале:

```sh
mvn test
```

Эта команда компилирует проект и запускает все тесты. После неё пример сортировки можно запустить так:

```sh
java -cp target/classes lab2.Lab2
```
