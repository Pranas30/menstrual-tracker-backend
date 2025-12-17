Period Buddy - AI Analysis Backend (Spring Boot)

This is the core logic and API layer for the Menstrual Cycle Tracker application. It handles user data processing and integrates with the Gemini AI model to provide personalized health insights.

🚀 Features

RESTful API: Provides endpoints for cycle analysis and data management.

AI Integration: Securely communicates with the Gemini 2.5 Flash LLM to generate contextual health summaries.

Security: Implemented Spring Security configurations to handle cross-origin (CORS) requests and protected API communication.

DTO Pattern: Uses Data Transfer Objects for clean and structured data exchange between the frontend and backend.

🛠️ Tech Stack

Language: Java 17

Framework: Spring Boot 3.3

Communication: REST API / JSON

AI Model: Gemini 2.5 Flash

Build Tool: Maven

⚙️ How to Run Locally

Clone the repository.

Ensure you have an API key from Google AI Studio.

Run the application using IntelliJ or the terminal:

./mvnw spring-boot:run -Dgemini.api.key=YOUR_ACTUAL_KEY_HERE


🏗️ Architecture

The backend follows a standard Controller-Service-Model architecture to ensure a clear separation of concerns, making the codebase maintainable and scalable.
