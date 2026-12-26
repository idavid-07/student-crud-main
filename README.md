# Student Registration System

Desktop Java Swing application for student login and CRUD management.

- **Student:** David Hany
- **ID:** 2431034
- **Package:** `studentregistration`

## Features
- Login screen (`LoginFrame`) with `Enter` key default button support.
- In-memory student storage (`StudentStore`) seeded with sample records starting from ID `2431034`.
- Dashboard (`StudentDashboard`) featuring:
    - **Add New Student** (`addStudent`) with input validation.
    - **Save Edit** (`editStudent`) to update the selected student record.
    - **Delete Selected** (`deleteStudent`) with confirmation dialog.
    - Live search and sorting using `TableRowSorter`.
- Immutable `Student` record model.

## Demo Credentials
- **Username:** `David Hany`
- **Password:** `2431034`

## Project Structure
- `src/studentregistration/Main.java` — Launches `LoginFrame` on the EDT.
- `src/studentregistration/LoginFrame.java` — Authentication window.
- `src/studentregistration/Student.java` — Immutable record for student fields.
- `src/studentregistration/StudentStore.java` — In-memory data and CRUD operations.
- `src/studentregistration/StudentDashboard.java` — Main table, search bar, form, and button logic.

## How to Run
### From IntelliJ IDEA
1. Open the project folder `student-crud-FCAI-main`.
2. Run `src/studentregistration/Main.java`.
3. Log in using `David Hany` / `2431034`.

### From Terminal (CLI)
```bash
javac -d out src/studentregistration/*.java
java -cp out studentregistration.Main