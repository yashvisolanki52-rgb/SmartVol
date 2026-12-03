# SmartVol — Smart Volunteer Coordination & Task Allocation System

A five-screen Spring Boot + Thymeleaf starter project:
1. Login
2. Dashboard
3. Volunteer directory
4. Task management
5. Smart matching and coordinator approval

## Requirements
- JDK 17 or newer
- Apache Maven
- MySQL Server

## 1. Create the database
Open MySQL Workbench or MySQL command line and run:

```sql
CREATE DATABASE smartvol;
```

## 2. Configure database credentials
Open `src/main/resources/application.properties`.
Set your MySQL username and password, or set environment variables:
- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

Do not commit real database passwords to GitHub.

## 3. Run in VS Code
Open the `SmartVol` folder in VS Code, open Terminal, then run:

```bash
mvn spring-boot:run
```

Open `http://localhost:8080/login`.

## Demo administrator
- Email: `admin@smartvol.org`
- Password: `ChangeMe123!`

Change this demo password immediately after first login. This is a starter/demo credential, not a production account.

## Volunteer registration
Use "Create volunteer account" on the login screen. New registrations receive the `VOLUNTEER` role and their profile is saved in MySQL.

## How the five pages work
- Dashboard reads counts and recent tasks from the database.
- Volunteers lists registered profiles.
- Task management saves task details to MySQL.
- Smart matching calculates a transparent rule-based score and sorts volunteers.
- The coordinator approves a recommendation; an assignment record is stored.

## Matching formula
Skill match 40%, availability 25%, location 15%, interests 10%, experience 5%, reliability 5%.

The current matching implementation is a demonstrator. Availability and location matching are simplified; before real NGO deployment, implement date/time overlap, distance calculation, assignment-capacity checks, notifications, attendance, feedback and audit logging.

## Security notes
- Passwords are BCrypt-hashed, and Spring Security authenticates against the MySQL `users` table.
- Spring Security protects application pages behind login.
- Registration only creates Volunteer accounts; it does not let visitors self-assign Admin or Coordinator roles.
- Use HTTPS, strong unique passwords, environment-based secrets, backups, CSRF protection (enabled by Spring Security), server-side validation and role-specific authorization before public deployment.
- This starter uses a single authenticated area for the demo. Add explicit Admin/Coordinator/Volunteer route permissions before production use.

## Important limitation
The five pages are implemented as five main screens; registration is an additional public form linked from the login screen. The matching feature is a weighted algorithm, not machine learning.
