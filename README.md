# Калькулятор 1.0

1. Запустите класс `Main`.
2. Введите первый операнд.
3. Введите оператор: `+`, `-`, `*` или `/`.
4. Введите второй операнд.
5. Получите результат вычисления.
6. Продолжайте расчеты или введите `Q` для выхода.

Пример:

```text
12.5
*
4
50.0
```

При некорректном вводе калькулятор выведет сообщение об ошибке и повторит текущий этап ввода.
Команду `Q` можно ввести на любом этапе.


## Сборка и тестирование (Java 21 + Maven)

```bash
mvn --settings .mvn/settings.xml clean verify
java -jar target/calculator-1.0.0.jar
```

Команда `verify` запускает тесты JUnit и собирает исполняемый JAR.
Файл `.mvn/settings.xml` указывает на зеркало Maven Central, чтобы избежать сбоев основного репозитория.
Для неинтерактивной проверки (Bash):

```bash
printf '12.5\n*\n4\nQ\n' | java -jar target/calculator-1.0.0.jar
```

Ожидаемый результат: `50.0`. Завершайте ввод командой `Q`.

## Docker (домашнее задание №2)

Ветка `docker-homework` содержит многоэтапный Dockerfile. На первом этапе
Maven собирает приложение и запускает тесты, на втором используется только
Java 21 JRE и собранный JAR. Сборка не требует локального Maven или Java,
достаточно установленного Docker.

### Собрать и запустить локально

```bash
docker build -t calculator:local .
docker run --rm -it calculator:local
```

Введите первое число, оператор, второе число; например, 12.5, *, 4.
Ожидаемый результат — 50.0. Для выхода введите Q.

### GitHub Actions и Container Registry

При push в `docker-homework` workflow `.github/workflows/docker.yml`
собирает и публикует образ в GitHub Container Registry (GHCR).
Каждый запуск получает тег с полным SHA коммита, а также тег `homework-2`.
Workflow собирает обычный одноархитектурный образ Linux, без дополнительных
provenance-аттестаций, чтобы упростить формат публикуемого манифеста.
Отдельная job на новом runner скачивает образ и проверяет его запуск.

```bash
docker pull ghcr.io/glebkaash/calculator-homework:homework-2
docker run --rm -it ghcr.io/glebkaash/calculator-homework:homework-2
```

Если пакет GHCR закрыт, перед pull нужно авторизоваться в реестре с учётной
записью, имеющей доступ к пакету (classic PAT с `read:packages`):

```bash
docker login ghcr.io -u <ваш-логин>
```

В качестве самостоятельного файла образ доступен в артефактах успешного
запуска Calculator Docker: скачайте `calculator-image`, распакуйте ZIP и
выполните `docker load -i calculator-image.tar.gz`. Команда выведет имя
образа и тег; их можно использовать в `docker run --rm -it ИМЯ:ТЕГ`.

### Автоматическая проверка

```bash
printf '12.5\n*\n4\nQ\n' | docker run --rm -i ghcr.io/glebkaash/calculator-homework:homework-2
```

Ожидается отдельная строка `50.0`. В workflow используется неизменяемый тег
с SHA конкретного коммита, чтобы проверять именно опубликованную сборку.
