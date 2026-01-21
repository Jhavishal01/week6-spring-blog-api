# Blog Management REST API

A comprehensive RESTful API for a blog management system built with Spring Boot 3.x.

## 🛠 Tech Stack
- **Java 17**
- **Spring Boot 3.x** (Web, Data JPA, Validation)
- **Database**: H2 (In-memory for Dev) / PostgreSQL (Production ready)
- **Documentation**: Swagger UI / OpenAPI
- **Build Tool**: Maven

## 🚀 Getting Started

### Prerequisites
- JDK 17+ installed
- Maven installed

### Installation
1. Clone the repository
2. Navigate to the project directory:
   ```bash
   cd week6-spring-blog-api
   ```
3. Build the project:
   ```bash
   mvn clean install
   ```
4. Run the application:
   ```bash
   mvn spring-boot:run
   ```

## 🔗 API Endpoints

### Posts
- `GET /api/posts` - Get all posts (pagination & sorting supported)
- `GET /api/posts/{id}` - Get post by ID
- `POST /api/posts` - Create a new post
- `PUT /api/posts/{id}` - Update a post
- `DELETE /api/posts/{id}` - Delete a post
- `GET /api/posts/category/{categoryId}` - Get posts by category

### Categories
- `GET /api/categories` - Get all categories
- `GET /api/categories/{id}` - Get category by ID
- `POST /api/categories` - Create a new category
- `PUT /api/categories/{id}` - Update a category
- `DELETE /api/categories/{id}` - Delete a category

### Comments
- `GET /api/posts/{postId}/comments` - Get comments for a post
- `POST /api/posts/{postId}/comments` - Add a comment to a post
- `GET /api/comments/{id}` - Get comment by ID
- `DELETE /api/comments/{id}` - Delete a comment

## 📚 Documentation
Once the application is running, you can access the Swagger UI documentation at:
http://localhost:8080/swagger-ui.html

## 🧪 Testing
Run the tests using Maven:
```bash
mvn test
```
