# ⚡ Interactive Quiz Engine (Spring Boot + MySQL + Vue 3)

A full-stack, enterprise-style RESTful Quiz Management and Evaluation System built with **Spring Boot 3**, **Spring Data JPA**, and **MySQL**, paired with a modern responsive **Vue 3** single-page application frontend styled with **Tailwind CSS**.

![Java](https://img.shields.io/badge/Java-23-orange.svg)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-4.1.0-green.svg)
![MySQL](https://img.shields.io/badge/MySQL-9.2-blue.svg)
![Vue.js](https://img.shields.io/badge/Vue.js-3.5-emerald.svg)
![Tailwind CSS](https://img.shields.io/badge/Tailwind-3.4-38bdf8.svg)
![License](https://img.shields.io/badge/License-MIT-purple.svg)
---

## 📸 Screenshots & Showcase

|                                    1. Taking the Quiz                                    |                  2. Instant Results & Feedback                   |
|:----------------------------------------------------------------------------------------:|:----------------------------------------------------------------:|
|                           ![Taking Quiz](screenshots/ss1.png)                            |               ![Quiz Results](screenshots/ss3.png)               |
| *Clean dark-mode interface displaying dynamic questions loaded from MySQL via REST API.* | *Detailed score card with real-time green/red question marking.* |

|                        3. Detailed Incorrect Feedback                         |                         4. Adding New Questions                          |
|:-----------------------------------------------------------------------------:|:------------------------------------------------------------------------:|
|                   ![Detailed Feedback](screenshots/ss4.png)                   |               ![Create Question Form](screenshots/ss2.png)               |
| *Highlights user's wrong choices in red while indicating the correct option.* | *Form interface to create new questions persisted directly to database.* |


## 🌟 Key Features

- **Robust RESTful Architecture:** Strict separation of concerns following the 3-tier architecture pattern (`Controller` $\rightarrow$ `Service` $\rightarrow$ `Repository` $\rightarrow$ `MySQL`).
- **DTO Security Pattern:** Utilizes Data Transfer Objects (`QuestionDTO`) to strip correct answers from `GET` payloads, ensuring client-side network inspection cannot reveal quiz answers prior to submission.
- **Data Persistence with ORM:** Automatic schema initialization and entity mapping powered by **Spring Data JPA** and **Hibernate** on a MySQL database.
- **Server-Side Input Validation:** Uses `jakarta.validation` annotations (`@NotBlank`, `@NotEmpty`, `@Min`) to ensure data integrity before reaching the business logic layer.
- **Centralized Exception Handling:** Intercepts `MethodArgumentNotValidException` using `@RestControllerAdvice` to deliver structured, readable field-level JSON error messages (`400 Bad Request`).
- **Modern Single-Page Application (SPA):** Built with Vue 3 and Tailwind CSS, featuring active response state management, automated evaluation scoring, and color-coded answer feedback.

---

## 🏗️ System Architecture

```text
                                  +-----------------------+
                                  |   Vue 3 Frontend      |
                                  | (Single Page Web App) |
                                  +-----------+-----------+
                                              |
                                      HTTP / JSON (Axios)
                                              |
                                              v
+-----------------------------------------------------------------------------------+
| Spring Boot Backend Application                                                   |
|                                                                                   |
|  +-----------------------+      +-----------------------+                         |
|  |    QuizController     | ---> | GlobalExceptionHandler| (Catches @Valid Errors) |
|  |  (REST API Endpoints) |      | (@RestControllerAdvice)|                         |
|  +-----------+-----------+      +-----------------------+                         |
|              |                                                                    |
|              v                                                                    |
|  +-----------------------+                                                        |
|  |      QuizService      | (Business Logic & Scoring)                             |
|  |    (Service Layer)    |                                                        |
|  +-----------+-----------+                                                        |
|              |                                                                    |
|              v                                                                    |
|  +-----------------------+                                                        |
|  |  QuestionRepository   | (Spring Data JPA Interface)                            |
|  |  (Repository Layer)   |                                                        |
|  +-----------+-----------+                                                        |
+--------------|--------------------------------------------------------------------+
               |
          JDBC Connection
               |
               v
+-----------------------------------------------------------------------------------+
| MySQL Database (quiz_db)                                                          |
|  - `questions` table (id, prompt, correct_answer_index)                           |
|  - `question_options` table (question_id, option_text)                            |
+-----------------------------------------------------------------------------------+