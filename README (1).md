# 🧠 SCM 2.0 — Smart Contact Management System

> **A secure, modern contact-management platform built to make personal contact organization simple, reliable, and protected.**

SCM 2.0 is a full-stack web application designed around **secure authentication, role-based access control, email verification, and efficient contact management**.

The project is built with **Spring Boot, Spring Security, OAuth2, Thymeleaf, and MySQL**, with a strong focus on backend security, clean architecture, and responsive user experience.

---

## ✨ Why SCM 2.0?

Managing contacts should be simple — but personal data should never be treated casually.

SCM 2.0 brings both ideas together:

**Organize contacts. Protect identities. Keep data under control.**

The application focuses on:

- 🔐 Secure authentication & authorization
- 🌐 Google & GitHub OAuth2 login
- 📧 Email verification
- 👥 Role-Based Access Control (RBAC)
- 📇 Contact management
- ⚡ Optimized backend & database operations
- 🎨 Server-side rendered UI with Thymeleaf
- 🗄️ MySQL-based persistent storage

---

## 🚀 Key Features

### 🔐 Authentication & Security

- Secure user authentication using **Spring Security**
- OAuth2 authentication with:
  - Google
  - GitHub
- Email verification workflow
- Role-based authorization
- Protected application resources
- Secure authentication flows

### 👤 Contact Management

SCM 2.0 provides a centralized place for users to manage their contacts and related information.

The system is designed around clean separation between:

**User → Authentication → Authorization → Contacts → Database**

### 🛡️ Role-Based Access Control

Different users can access functionality according to their assigned roles.

This provides an additional security layer beyond simple login authentication.

### ⚡ Performance Focus

The project includes backend and SQL optimization work focused on improving application responsiveness.

> API response time was improved by **up to 40%** through Spring Security workflow and SQL query optimization.

---

## 🏗️ Technology Stack

| Layer | Technology |
|---|---|
| Language | ☕ Java |
| Backend | Spring Boot |
| Security | Spring Security |
| Authentication | OAuth2 |
| Frontend | Thymeleaf |
| Database | MySQL |
| ORM / Persistence | Spring Data JPA / Hibernate |
| Build Tool | Maven |
| API Testing | Postman |
| Version Control | Git & GitHub |

---

## 🧩 High-Level Architecture

```text
                    ┌──────────────────────┐
                    │      Web Browser     │
                    └──────────┬───────────┘
                               │
                               ▼
                    ┌──────────────────────┐
                    │     Thymeleaf UI     │
                    └──────────┬───────────┘
                               │
                               ▼
                    ┌──────────────────────┐
                    │    Spring MVC Layer  │
                    └──────────┬───────────┘
                               │
                               ▼
                    ┌──────────────────────┐
                    │   Service / Business │
                    │       Logic          │
                    └──────────┬───────────┘
                               │
                               ▼
                    ┌──────────────────────┐
                    │ Spring Data JPA /    │
                    │ Hibernate            │
                    └──────────┬───────────┘
                               │
                               ▼
                    ┌──────────────────────┐
                    │       MySQL DB       │
                    └──────────────────────┘

       ┌─────────────────────────────────────────────┐
       │              Authentication                 │
       │  Google OAuth2  │  GitHub OAuth2  │ Email  │
       └─────────────────────────────────────────────┘
```

---

## 📂 Project Structure

```text
scm2.0/
│
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── .../
│   │   │
│   │   └── resources/
│   │       ├── static/
│   │       │   ├── css/
│   │       │   ├── js/
│   │       │   └── images/
│   │       │
│   │       ├── templates/
│   │       │   └── ...
│   │       │
│   │       └── application.properties
│   │
│   └── test/
│
├── pom.xml
├── .gitignore
└── README.md
```

> Adjust the package names and folders above if your local SCM 2.0 structure differs.

---

## ⚙️ Getting Started

### 1️⃣ Clone the Repository

```bash
git clone https://github.com/YOUR_USERNAME/scm2.0.git
```

```bash
cd scm2.0
```

### 2️⃣ Configure MySQL

Create a MySQL database:

```sql
CREATE DATABASE scm2;
```

Then configure your database connection in:

```text
src/main/resources/application.properties
```

Example:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/scm2
spring.datasource.username=YOUR_USERNAME
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### 3️⃣ Configure OAuth2

For Google and GitHub authentication, configure the required OAuth2 client credentials in your application configuration.

**Never commit real client IDs, client secrets, database passwords, API keys, or other credentials to GitHub.**

Use environment variables or a local configuration file instead.

### 4️⃣ Run the Application

Using Maven:

```bash
mvn spring-boot:run
```

Or build the project:

```bash
mvn clean package
```

Then run the generated JAR:

```bash
java -jar target/<your-application-name>.jar
```

---

## 🔑 Security Design

Security is one of the core goals of SCM 2.0.

```text
                 ┌───────────────┐
                 │     User      │
                 └───────┬───────┘
                         │
                         ▼
                ┌─────────────────┐
                │ Authentication  │
                └────────┬────────┘
                         │
              ┌──────────┴──────────┐
              │                     │
              ▼                     ▼
       ┌─────────────┐       ┌──────────────┐
       │ Local Login │       │   OAuth2     │
       └──────┬──────┘       │ Google/GitHub│
              │              └──────┬───────┘
              └──────────┬──────────┘
                         ▼
                ┌─────────────────┐
                │ Authorization   │
                │      RBAC       │
                └────────┬────────┘
                         ▼
                ┌─────────────────┐
                │ Protected Data  │
                └─────────────────┘
```

---

## 📈 Engineering Highlights

### ⚡ Performance Optimization

The project focused on improving backend responsiveness through:

- Spring Security workflow optimization
- SQL query optimization
- Efficient database interaction
- Cleaner backend processing

**Result:** API response time improved by **up to 40%**.

### 🔒 Secure Access

The application combines:

`Spring Security + OAuth2 + Email Verification + RBAC`

to create a stronger authentication and authorization workflow.

---

## 🧪 Testing & Development Tools

The application can be tested and debugged using:

- **Postman** — API/request testing
- **Maven** — dependency management & builds
- **Git** — version control
- **MySQL** — database management

---

## 🖥️ Screenshots

> Add your actual application screenshots here to make the repository more visually impressive.

### 🏠 Home / Dashboard

```text
Add screenshot here
```

### 🔐 Login / Authentication

```text
Add screenshot here
```

### 📇 Contact Management

```text
Add screenshot here
```

---

## 🌟 What This Project Demonstrates

SCM 2.0 is more than a CRUD application.

It demonstrates practical experience with:

- Object-Oriented Java development
- Spring Boot application development
- Spring Security
- OAuth2 authentication
- Role-Based Access Control
- MySQL database design and queries
- Backend performance optimization
- Server-side rendering with Thymeleaf
- Git/GitHub workflow
- Secure application development

---

## 🔮 Future Improvements

Potential next steps for SCM 2.0:

- [ ] REST API layer for frontend/mobile clients
- [ ] Advanced contact search & filtering
- [ ] Pagination for large contact collections
- [ ] Profile picture / image management
- [ ] Cloud deployment
- [ ] Docker containerization
- [ ] Automated CI/CD pipeline
- [ ] Comprehensive unit & integration test coverage
- [ ] Centralized exception handling & API response standards

---

## 👨‍💻 Developer

**Subhadip Pati**

Java Backend Developer | Spring Boot | Spring Security | MySQL

I enjoy building secure backend systems, solving challenging engineering problems, and turning ideas into reliable software.

### 🧩 Problem Solving

**1,550+ DSA problems solved**

- LeetCode: **850+**
- GeeksforGeeks: **700+**

---

## ⭐ Support

If you find SCM 2.0 useful or interesting:

**⭐ Star the repository**

It helps the project reach more developers and motivates further improvements.

---

<div align="center">

### 🔐 SCM 2.0

**Secure. Simple. Structured.**

*Built with Java & Spring Boot.*

</div>
