# ⏱️ Time Tracker (Spring Boot + MySQL)

A backend application to track daily activities and manage time efficiently within a 24-hour limit.

---

## 🚀 Features

- Add daily activities with time tracking
- Ensures total time does not exceed 24 hours
- Categorize activities as Productive / Non-Productive
- View total hours, remaining hours, and productive time
- RESTful APIs for all operations

---

## 🛠️ Tech Stack

- Java
- Spring Boot
- Spring Data JPA (Hibernate)
- MySQL
- Postman

---

## 📂 Project Structure

- Controller → Handles API requests  
- Service → Business logic  
- Repository → Database operations  
- Model → Entity classes  

---

## ⚙️ API Endpoints

### ➤ Add Activity
POST /activities

```json
{
  "name": "Study",
  "hours": 4,
  "category": "Productive"
}
