# Git Version Control Project — Student Management System

## Introduction

This project demonstrates the complete usage of Git and GitHub for version control alongside the development of a **Student Management System** using Spring Boot, Java, Maven, and HTML/CSS.

The objective was to create a web application that allows:

* Managing student records
* Generating ID cards
* Updating and storing student marks
* Displaying academic analytics

All development activities were tracked with Git, including commits, branching, merging, and conflict resolution, followed by pushing the final repository to GitHub.

This README includes Git commands used, screenshots, challenges faced, commands to build/run the project, and a conclusion summarizing the learning outcomes.

---

## 📝 Project Description

The project contains the following modules:

### Backend

* **StudentManagementWebApplication.java** – Main Spring Boot application class
* **StudentController.java** – Handles HTTP requests related to students
* **StudentService.java** – Contains business logic for student operations
* **StudentRepository.java** – Spring Data JPA repository for database interactions
* **Student.java** – Entity class representing a student in the database

### Frontend Templates (`src/main/resources/templates`)

* **index.html** – Homepage with navigation and student overview
* **search.html** – Search page with enhanced filters and premium options
* **id-card.html** – Generates student ID cards
* **statistics.html** – Analytics dashboard showing academic performance

### Features

* Add, update, and delete student records
* Generate student ID cards
* Enhanced search page with premium features
* Analytics dashboard for student academic insights
* Responsive UI with dark/light mode toggle
* Frontend animations and improved design

---

## 💻 Technologies Used

* **Java 17+** – Core backend programming language
* **Spring Boot** – Framework for building RESTful APIs and MVC architecture
* **Maven** – Project build and dependency management
* **MySQL** – Database to store student records and analytics
* **HTML5 / CSS3 / JavaScript** – Frontend structure and styling
* **Thymeleaf** – Server-side template engine
* **Bootstrap 5** – Responsive design framework
* **Git & GitHub** – Version control and repository hosting
* **VS Code / IntelliJ IDEA** – Development environment

---

## 🚀 Build & Run Project

### Run Maven Project

```bash
# Navigate to project root
cd student-management-system/student-management-web

# Clean and build the project
mvn clean install

# Run the Spring Boot application
mvn spring-boot:run
```

### Generate WAR File

```bash
# Package the project as a WAR file
mvn clean package

# The generated WAR file will be located in:
# target/student-management-web.war
```

*Open your browser at `http://localhost:8080` to access the application.*

---

## Git Commands Used

1. **Initialize Repository**

```bash
git init
```

2. **Add and Commit Files**

```bash
git add .
git commit -m "Initial commit"
```

3. **Create Branches**

```bash
git branch feature
git branch test
git branch bugfix
git branch experiment
```

4. **Switch Between Branches**

```bash
git checkout feature
git checkout bugfix
git checkout master
```

5. **Merge Branches**

```bash
git checkout master
git merge feature
git merge test
# Resolve merge conflicts if any
git commit -m "merge conflicts resolved"
```
6. **Merge Conflict was there**

Edit same line in two branches → merge → resolve → commit.

7. **Pull Repository**

```bash
git pull origin master
``` 
8. **Clone Repository**

```bash
git clone https://github.com/Shreya2456/Student-management-system.git
```

9. **Add Remote Repository**

```bash
git remote add origin https://github.com/Shreya2456/Student-management-system.git
```

10. **Push Changes**

```bash
git push -u origin master
```

---

## Screenshots

### Image1

![Image1](screenshot/img1.png)

### Image2

![Image2](screenshot/img2.png)

### Image3

![Image3](screenshot/img3.png)

### Image4

![Image4](screenshot/img4.png)

### Image4

![Image4](screenshot/img4.png)

### Image5

![Image5](screenshot/img5.png)

### Image6

![Image6](screenshot/img6.png)

### Image7

![Image7](screenshot/img7.png)

### Image8

![Image8](screenshot/img8.png)

*

---

## Challenges Faced

* Understanding and resolving **merge conflicts**
* Remembering correct Git commands for staging, committing, and branching
* Managing multiple branches simultaneously
* Maintaining clean commit history with proper messages
* Adjusting frontend for responsiveness and smooth dark/light mode toggle

---

## Conclusion

This project helped me understand essential Git and development concepts:

* Working directory vs staging area
* Committing changes
* Creating, switching, and merging branches
* Resolving merge conflicts
* Setting up GitHub remote repository and pushing code
* Developing a full-stack Student Management System with Spring Boot and responsive frontend
* Writing clear project documentation using Markdown

---

