# Leave Management System

## Project Overview
This repository contains a **Leave Management System** built with:
- **Frontend**: Angular 20+ (Bootstrap UI)
- **Backend**: Java Spring Boot (Maven) exposing REST APIs
- **Database**: MySQL

The folder structure is:
```
leave management/
│
├─ backend/               # Spring Boot backend
│   ├─ pom.xml
│   └─ src/main/java/com/example/leavemanagement/LeaveManagementApplication.java
│   └─ src/main/resources/application.properties
│   └─ ... (entities, repositories, services, controllers, security)
│
├─ frontend/              # Angular project (to be generated later)
│   └─ ...
│
└─ README.md               # This file
```

---

## Prerequisites
| Tool | Version |
|------|---------|
| **Java JDK** | 17 (or newer) |
| **Maven** | 3.9+ |
| **MySQL** | 8.0+ |
| **Node.js** | 20+ (for the Angular frontend) |
| **Angular CLI** | 20+ (`npm i -g @angular/cli`) |

Make sure the above tools are installed and added to your system `PATH`.

---

## 1. Set up MySQL Database
1. Start MySQL service.
2. Create a database used by the application:
```sql
CREATE DATABASE leave_management;
```
3. (Optional) Create a dedicated MySQL user:
```sql
CREATE USER 'lms_user'@'localhost' IDENTIFIED BY 'your_password';
GRANT ALL PRIVILEGES ON leave_management.* TO 'lms_user'@'localhost';
FLUSH PRIVILEGES;
```
4. Edit **backend/src/main/resources/application.properties** to match your credentials:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/leave_management?useSSL=false&serverTimezone=UTC
spring.datasource.username=lms_user   # or root if you kept the default
spring.datasource.password=your_password
```
   *If you kept the default `root` user, simply leave the username as `root` and set the password accordingly.*

---

## 2. Build and Run the Backend
Open a **PowerShell** (or Command Prompt) and execute the following commands:
```powershell
# Navigate to the backend folder
cd "C:\Users\pranavsai kumar\Desktop\leave management\backend"

# Clean and compile the project
mvn clean install

# Run the application (development mode)
mvn spring-boot:run
```
The server will start on **http://localhost:8080** (as defined in `application.properties`).

### Alternative: Run the packaged JAR
After `mvn clean install`, a JAR is produced in `target/`:
```powershell
java -jar target/leave-management-backend-0.0.1-SNAPSHOT.jar
```

---

## 3. Verify the Backend is Working
You can quickly test the health endpoint (Spring Boot provides one by default):
```powershell
curl http://localhost:8080/actuator/health
```
You should receive a JSON response like:
```json
{"status":"UP"}
```
Additionally, test the auth endpoint (replace **your_payload** with actual JSON):
```powershell
curl -X POST http://localhost:8080/api/auth/register -H "Content-Type: application/json" -d "{ \"name\": \"John Doe\", \"email\": \"john@example.com\", \"password\": \"Secret123\", \"department\": \"HR\", \"role\": \"EMPLOYEE\" }"
```
A successful registration returns the created user (or a JWT token if you later enable it).

---

## 4. Run the Angular Frontend (once generated)
> **Note:** The Angular project skeleton has not been generated yet. When you are ready, run the following steps inside the `frontend` folder:
```powershell
# Navigate to the Angular project directory
cd "C:\Users\pranavsai kumar\Desktop\leave management\frontend"

# Install dependencies
npm install

# Serve the application (development server on http://localhost:4200)
ng serve --open
```
The Angular app will communicate with the Spring Boot API at `http://localhost:8080`. CORS is already enabled in the backend.

---

## 5. Optional: Docker Setup (advanced)
If you prefer containerised execution, you can create Docker images for both backend and database:
1. **MySQL** – use the official image and mount a volume for persistence.
2. **Backend** – add a `Dockerfile` that copies the built JAR and runs `java -jar`.
3. **Frontend** – build the Angular app (`ng build --prod`) and serve it with an Nginx container.

Docker Compose can orchestrate the three services. This is optional and not required for a simple local run.

---

## 6. Common Troubleshooting
| Symptom | Cause | Fix |
|----------|-------|-----|
| `Cannot connect to MySQL` | Wrong credentials or DB not running | Verify MySQL service, check `application.properties` values, ensure database `leave_management` exists |
| `Port 8080 already in use` | Another process occupies the port | Change `server.port` in `application.properties` to a free port, e.g., `8081` |
| `Compilation errors` | Missing Maven dependencies or JDK version mismatch | Ensure JDK 17 is active (`java -version`), run `mvn clean install` to download dependencies |
| `CORS blocked` | Backend CORS not configured | Spring Boot includes `@CrossOrigin` annotations or a global `CorsConfigurationSource` – already added in the initial template |

---

## 7. Next Development Steps
- Implement **entity** classes (`Employee`, `LeaveRequest`).
- Create **repositories**, **services**, **controllers** with the REST endpoints described in the specification.
- Add **JWT** (or session‑based) authentication and role‑based authorization.
- Generate the **Angular** project skeleton, services, routes, and UI components.
- Write unit/integration tests for both backend and frontend.

Feel free to ask for any of the above implementations or further guidance!
