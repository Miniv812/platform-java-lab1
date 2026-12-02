# Лабораторна робота №1: Сучасні можливості Java та підхід Data-Oriented Programming (DOP)

**Дисципліна:** Розробка програмного забезпечення на платформі Java

**Виконав:** Студент групи ІО-44, Чмуленко Владислав 

**Номер залікової книжки: 4421  

**Варіант:** $V = 4421 \bmod 3 = 2$ (Система сповіщень)

---

## Опис реалізації

У межах лабораторної роботи реалізовано предметну модель та сервіс обробки сповіщень у пакеті `ua.kpi.comsys.dop` із дотриманням принципів Data-Oriented Programming (DOP):

* **Незмінна ієрархія даних (`Notification`):** спроєктована як публічний `sealed interface`, що обмежує можливі реалізації трьома `record`-класами:
    * `TextMsg(String sender, String text)` — текстове повідомлення;
    * `ImageMsg(String sender, String url, int sizeKb)` — зображення з URL та розміром у кілобайтах;
    * `AudioMsg(String sender, int durationSeconds)` — аудіоповідомлення з тривалістю у секундах.
* **Валідація даних:** у компактних конструкторах кожного `record` перевіряються текстові поля на `null` та `isBlank()`, а числові параметри (`sizeKb`, `durationSeconds`) — на додатність (`> 0`). При порушенні умов генерується `IllegalArgumentException`.
* **Бізнес-логіка (`NotificationProcessor`):** винесена в окремий клас-обробник. Метод `process(Notification)` перевіряє вхідний аргумент на `null` та використовує вичерпний `switch` expression із Pattern Matching (без гілки `default`) і Text Blocks (`"""`) для форматування результату.
* **Модульне тестування (`NotificationProcessorTest`):** реалізовано набір JUnit 5 тестів, що перевіряють форматування кожного типу повідомлень, обробку `null` в обробнику та валідацію всіх граничних значень у конструкторах `record`.

---
## Інструкція зі збірки та запуску тестів

### Передумови
Для локальної збірки та запуску проєкту необхідно мати встановлені:
* **Java Development Kit (JDK)** версії 21 або 25;
* **Git** (для клонування репозиторію).

Перевірити активну версію Java у терміналі можна командою:

```bash
java -version
```

### Покроковий запуск через консоль (Gradle Wrapper)

Проєкт використовує Gradle Wrapper, тому попередньо встановлювати Gradle у систему не потрібно.

1. **Клонуйте репозиторій та перейдіть у директорію проєкту:**

```bash
git clone https://github.com/Miniv812/platform-java-lab1.git
```

2. **Запустіть очищення, компіляцію та виконання всіх юніт-тестів:**

* Для **Windows (PowerShell / CMD)**:

```powershell
.\gradlew.bat clean test
```

* Для **Linux / macOS / Git Bash**:

```bash
./gradlew clean test
```

3. **Перегляд детального HTML-звіту про тестування:**
   Після завершення команди згенерований звіт JUnit 5 доступний за шляхом:
   `build/reports/tests/test/index.html` (відкривається у будь-якому браузері).

### Запуск через IntelliJ IDEA
1. Відкрийте проєкт через `File` → `Open...` та оберіть кореневу папку репозиторію
2. Дочекайтеся завершення синхронізації Gradle
3. Перейдіть до файлу `src/test/java/ua/kpi/comsys/dop/NotificationProcessorTest.java` та натисніть зелену іконку запуску поруч із назвою класу (**Run 'NotificationProcessorTest'**).

---

## Результати роботи

### Запуск юніт-тестів у IntelliJ IDEA
<img width="974" height="268" alt="изображение" src="https://github.com/user-attachments/assets/d7daeac0-7d02-450c-99e3-b45707b33dac" />

### Виконання тестів у консолі через Gradle
<img width="974" height="117" alt="изображение" src="https://github.com/user-attachments/assets/9fb4e6ea-f58c-40cc-99b9-d44b9e4d5613" />

### Згенерований звіт JUnit 5 з `build/reports/tests/test/index.html`
<img width="974" height="383" alt="изображение" src="https://github.com/user-attachments/assets/975297dd-4e7b-465c-9abc-93d664ef38ba" />
