# FEDERATION WEBSITE AND CRM

A unified backend REST API built with **Java**, **Spring Boot**, and **PostgreSQL** to manage the public website, contact database, athlete profiles, applications, sponsorships, targeted campaigns, and competition results for **Volleyball** and **Cycling** federations.


## TABLE OF CONTENTS
1. [Project Overview & Architecture](#project-overview--architecture)
2. [Technology Stack & Dependencies](#technology-stack--dependencies)
3. [Data Model (14 Entities)](#data-model-14-entities)
4. [Entity Relationships](#entity-relationships)
5. [Entity-Relationship Diagram (ERD)](#entity-relationship-diagram-erd)
6. [Authentication & Authorization](#authentication--authorization)
7. [Users, Roles & Responsibilities](#users-roles--responsibilities)
8. [Local Setup & Environment Variables](#local-setup--environment-variables)
9. [Running the Application & Swagger UI](#running-the-application--swagger-ui)
10. [Team Collaboration & Schema Rules](#team-collaboration--schema-rules)

---

## PROJECT OVERVIEW & ARCHITECTURE

This system is a **multi-sport Federation CRM and Website backend** built on **Spring Boot**. It separates data per sport (`VOLLEYBALL` and `CYCLING`) under the `Federation` entity so each federation manages its own organisations, contacts, staff accounts, content, and competitions cleanly inside a single normalized database.

* **Framework:** Spring Boot 4.2.1
* **Language:** Java 21
* **Database:** PostgreSQL (`FederationWebsite_db`)
* **Schema Management:** Hibernate (`ddl-auto=update`)
* **Build Tool:** Maven (via `mvnw` / `mvnw.cmd`)
* **Packaging:** JAR

---

## TECHNOLOGY STACK & DEPENDENCIES

| Dependency | Artifact / Version | Why We Use It |
| :--- | :--- | :--- |
| **Spring Web** | `spring-boot-starter-web` | Builds RESTful API endpoints using Spring MVC and embedded Apache Tomcat. |
| **Spring Data JPA** | `spring-boot-starter-data-jpa` | Maps the 14 Java entities to PostgreSQL tables and handles database queries via Hibernate. |
| **PostgreSQL Driver** | `postgresql` | Connects the Spring Boot application to the PostgreSQL database (`FederationWebsite_db`). |
| **Validation** | `spring-boot-starter-validation` | Validates incoming request fields (e.g., required names, emails, valid values) before saving to the database. |
| **Spring Security** | `spring-boot-starter-security` | Protects endpoints, hashes staff passwords, and enforces role-based access control (RBAC). |
| **JJWT API** | `io.jsonwebtoken:jjwt-api:0.13.0` | Public API used to generate, sign, and parse JSON Web Tokens (JWT) for stateless authentication. |
| **JJWT Impl** | `io.jsonwebtoken:jjwt-impl:0.13.0` (`runtime`) | Internal runtime engine that performs JWT signing and verification. |
| **JJWT Jackson** | `io.jsonwebtoken:jjwt-jackson:0.13.0` (`runtime`) | Converts JWT headers and claims to and from JSON at runtime. |
| **Lombok** | `org.projectlombok:lombok` | Reduces boilerplate Java code (getters, setters, constructors, builders). |
| **Spring Boot DevTools** | `spring-boot-devtools` | Provides faster restarts and smoother local development experience. |
| **Java Mail Sender** | `spring-boot-starter-mail` | Sends emails for notifications and targeted `Campaign` blasts via SMTP. |
| **SpringDoc OpenAPI** | `springdoc-openapi` | Automatically generates interactive OpenAPI / Swagger UI documentation for testing endpoints. |

---

## DATA MODEL (14 ENTITIES)

| # | Entity (Class) | Purpose in the System |
| :--- | :--- | :--- |
| 1 | **`Federation`** | Top-level tenant (`VOLLEYBALL` or `CYCLING`). Stores name, sport, domain, and branding to isolate data per sport. |
| 2 | **`Organisation`** | Stores clubs, teams, sponsors, media houses, schools, and partners affiliated with a federation. |
| 3 | **`Contact`** | Core CRM person record (player, rider, coach, referee, commissaire, official, fan, journalist) with contact info, tags, and communication consent. |
| 4 | **`Athlete_Profile`** | Extends `Contact` with sport-specific details (Volleyball: position, height; Cycling: category, UCI ID) and licence status. |
| 5 | **`User`** | Login accounts for federation staff/admins who manage the CRM. Separated from `Contact` so CRM contacts do not automatically have dashboard access. |
| 6 | **`Interaction`** | Logs communication history (call, meeting, email, note) against a `Contact` or `Organisation`. |
| 7 | **`Task`** | Internal reminders and follow-ups assigned to a `User`, linked to a `Contact`, `Organisation`, or `Application`. |
| 8 | **`Application`** | Captures website form submissions (affiliation, registration, licence, accreditation, enquiry), review status, and final decision. |
| 9 | **`Deal`** | Tracks sponsorship pipeline records (sponsor organisation, stage, value in RWF, start/end dates, and agreed benefits). |
| 10 | **`Segment`** | Saves dynamic audience filter rules (e.g., *Role = Coach AND District = Kigali AND Consent = true*) for targeting. |
| 11 | **`Campaign`** | Represents an actual email or SMS blast sent to a `Segment`, storing message body, send timestamp, and delivery stats. |
| 12 | **`Content`** | Powers the public website (news, events, pages, documents) with multi-language translations and publishing dates. |
| 13 | **`Competition_Event`** | Metadata for a single match, race, or stage (title, sport, round/stage, date, and standings). |
| 14 | **`Competition_Data`** | Actual results inside an event (volleyball set scores or cycling rider finish times and classifications). |

## ENTITY-RELATIONSHIP DIAGRAM (ERD)
there is diagram of it.

## What any one have to  work on and change 

spring.application.name=FederationWebsiteAndCRM  (you have to make sure your project name is this).
spring.datasource.url=jdbc:postgresql://localhost:5432/FederationWebsite_db (you have to make sure your database named this name).
spring.datasource.username=${DB_USERNAME:postgres} (the username of database you are using).
spring.datasource.password=${DB_PASSWORD} (your database password)

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

# JWT (wired in Phase 2)
app.jwt.secret=${JWT_SECRET}
app.jwt.expiration-ms=86400000

# Mail (optional / campaign delivery)
spring.mail.host=${MAIL_HOST:localhost}
spring.mail.port=${MAIL_PORT:1025}
spring.mail.username=${MAIL_USERNAME:}
spring.mail.password=${MAIL_PASSWORD:}




