# QuizApplication 🎯

A Spring Boot–based **Quiz Application** that allows users to practice and test their knowledge across different categories and difficulty levels.  

---

## ✨ Features
- Add, update, and manage quiz questions.
- Categorize questions by subject (e.g., Java, Python, etc.).
- Difficulty levels: Easy, Medium, Hard.
- REST APIs for CRUD operations on questions.
- Supports JSON-based question format.
- Extensible for integration with a frontend (React, Angular, etc.) or mobile app.

---

🚀 Getting Started
1. Clone the repository
git clone https://github.com/your-username/QuizApplication.git
cd QuizApplication

2. Configure Database

Update application.properties (or application.yml) with your database credentials:

spring.datasource.url=jdbc:mysql://localhost:3306/quizdb
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

3. Run the Application
mvn spring-boot:run


The app will be available at:
👉 http://localhost:9090

📡 API Endpoints
Method	Endpoint	Description
POST	/questions	Add a new question
GET	/questions	Get all questions
GET	/questions/{id}	Get question by ID
PUT	/questions/{id}	Update an existing question
DELETE	/questions/{id}	Delete a question
🛠️ Tech Stack

Backend: Spring Boot, Spring Data JPA

Database: MySQL (or H2 for in-memory testing)

Build Tool: Maven

🤝 Contribution

Contributions are welcome!

Fork this repo

Create a new branch: feature/your-feature

Commit changes and push

Open a Pull Request

📄 License

This project is licensed under the MIT License.
Feel free to use and modify it. 🚀
