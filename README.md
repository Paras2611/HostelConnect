# HostelConnect (Hostel Management System)

HostelConnect is a Spring Boot web application designed to bridge the gap between students seeking accommodation and property owners listing hostels or PG accommodations. The system provides role-based interfaces with dynamic dashboards, automated database seeding, and real-time management.

---

## 🚀 Key Features

*   **Role-Based Access Control**:
    *   **Admin**: System-wide view with analytics, including total listing metrics, average prices, and property distributions.
    *   **Property Owner**: Dedicated dashboard to publish, view, and delete hostel or PG listings, complete with detailed descriptions, pricing, and facilities.
    *   **Student**: Search and browse listings based on location, proximity to colleges, pricing, and provided amenities.
*   **Auto-Registration System**: Login automatically creates standard simulation accounts for property owners and students upon first access.
*   **Automated Data Seeding**: Automatically populates database tables with local colleges and default listings on application startup.
*   **In-Memory Database**: Integrates with an H2 SQL database, allowing fast development and local testing.

---

## 🛠️ Technology Stack

*   **Java 21**
*   **Spring Boot 3.4.0**
    *   *Spring Web* (REST and MVC Controller architecture)
    *   *Spring Data JPA* (Object Relational Mapping)
    *   *Thymeleaf* (Dynamic HTML templates)
    *   *Spring Boot DevTools* (Automatic restarts and live reloading)
*   **H2 Database** (In-memory datastore)
*   **Project Lombok** (Java boilerplate reduction)

---

## 📁 Directory Structure

```text
backend/
├── src/
│   └── main/
│       ├── java/com/hostelconnect/
│       │   ├── controller/          # MVC Controllers (Auth, Dashboard, Listing)
│       │   ├── entity/              # JPA Data Entities (User, College, Listing)
│       │   ├── repository/          # Spring Data JPA Repositories
│       │   ├── service/             # Business Logic & Analytics Services
│       │   ├── DataSeeder.java      # Startup database population logic
│       │   └── HostelConnectApp...  # Main Application class
│       └── resources/
│           ├── templates/           # Thymeleaf HTML5 layouts and dashboards
│           └── application.prop...  # App configurations (port, database connection)
├── .gitignore                       # Repository exclusion rules
├── pom.xml                          # Maven build and dependency definition
└── README.md                        # Documentation
```

---

## 🛫 Getting Started

### Prerequisites

Ensure you have the following installed on your machine:
*   [Java Development Kit (JDK) 21](https://www.oracle.com/java/technologies/downloads/)
*   [Apache Maven](https://maven.apache.org/)

### Running the Application

1. Clone or navigate to the project directory:
   ```bash
   cd d:/ProjectFiles/Hostel-Connect/backend
   ```
2. Run the application using Maven:
   ```bash
   mvn spring-boot:run
   ```
3. Open your browser and navigate to:
   ```text
   http://localhost:8080
   ```

### Database Console

Access the in-memory H2 database directly through your web browser:
*   **URL**: `http://localhost:8080/h2-console`
*   *Note*: Console settings are preconfigured in `application.properties`.

---

## 🔑 Test Credentials

To preview the application features, use the following login credentials:

| Role | Email | Password | Behavior |
| :--- | :--- | :--- | :--- |
| **Admin** | `admin@hostel.com` | `admin123` | Log in as system administrator |
| **Owner** | *Any email* (e.g., `owner@hostel.com`) | *Any* | Automatically creates and logs in to an owner account |
| **Student** | *Any email* (e.g., `student@hostel.com`) | *Any* | Automatically creates and logs in to a student account |
