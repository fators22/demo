#  Library App — Spring Boot Demo

A full-stack web application built with **Spring Boot** on the backend and **Bootstrap** on the frontend. Demonstrates REST API design, JDBC database access, and SQL vs. Java-side filtering — built for classroom instruction.


##  Tech Stack

| Layer      | Technology                        |
|------------|-----------------------------------|
| Backend    | Java 17+, Spring Boot, Spring Web |
| Database   | SQLite + Spring JDBC (JdbcTemplate) |
| Frontend   | HTML, Bootstrap 5, JavaScript (Fetch API) |


## Project Structure

```
src/main/java/
├── DemoController.java   # REST endpoints
├── DemoService.java      # DB access + RowMapper Interface implementation
└── Book.java             # Model class

src/main/resources/static/
└── index.html            # Bootstrap frontend (carousel, book cards, search)
```


## 🗄 Database Schema

```sql
CREATE TABLE books (
    num        INT,
    title      TEXT,
    author     TEXT,
    publisher  TEXT,
    isbn       TEXT,
    date       TEXT,
    weeks      INT
);
```

---

## 🔌 API Endpoints

| Method | Endpoint              | Description                                        |
|--------|-----------------------|----------------------------------------------------|
| GET    | `/api/books`          | Returns all books                                  |
| GET    | `/api/books/{term}`   | Searches by title or author (Java-side filter)     |
| GET    | `/api/books/s`        | Finds books by author (SQL `WHERE` clause)         |
| GET    | `/api/hello/{n}`      | Test/greeting endpoint                             |

---

## 🖥 Frontend Features

- **Bootstrap 5** navbar with Home, All Books, and Search links
- **Carousel** hero banner ("Built with Spring Boot")
- **Book cards** grid displaying title, author, publisher, ISBN, date, weeks on list
- **Search by author** via navbar input (calls `/api/books/s?author=`)

---

## ⚡ Performance Comparison (Teaching Focus)

Two search strategies are timed with `System.nanoTime()`:

- **`/api/books/{term}`** — loads all rows, filters in Java loop
- **`/api/books/s?author=`** — delegates filtering to SQL `WHERE` clause

Console output:
```
Java time: 123456
SQL time:  45678
```

Demonstrates why **SQL-side filtering** outperforms in-memory iteration — especially as data grows.

---

## ⚠️ SQL Injection Demo

`getBooksByAuthors()` uses **string concatenation** in the SQL query — intentionally vulnerable for classroom demonstration. Students can compare this against a parameterized query fix.

---

## ▶️ Running the Project

```bash
git clone <repo-url>
cd library-app

# Run with Maven
./mvnw spring-boot:run

# Open browser
http://localhost:8080
```

---

## 📝Notes

This project is used to demonstrate:
1. `JdbcTemplate` + `RowMapper` pattern
2. REST API design with `@RestController`
3. Java vs. SQL filtering performance
4. SQL injection vulnerability and prevention
5. Connecting a Bootstrap frontend to a Spring Boot backend via Fetch API# demo
