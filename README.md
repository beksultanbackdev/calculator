# Calculator Pet Project

A simple Spring Boot calculator application that evaluates mathematical expressions and stores calculation history in a database.

## Features

- **Expression Evaluation**: Supports basic arithmetic operations (+, -, *, /) and parentheses
- **Database Storage**: All calculations are stored in H2 database
- **CRUD Operations**: Full Create, Read, Update, Delete functionality
- **API Versioning**: All endpoints are versioned under `/api/v1`
- **Web Interface**: Beautiful user interface with Thymeleaf templating
- **Search**: Search calculations by expression
- **Statistics**: Get calculation statistics
- **Error Handling**: Comprehensive error handling with proper HTTP status codes

## Technology Stack

- **Spring Boot 3.2.0**
- **Java 17**
- **Spring Data JPA**
- **H2 Database** (in-memory)
- **Thymeleaf** (templating engine)
- **Bootstrap 5** (UI framework)
- **Maven**

## Web Interface

### Main Application URL: `http://localhost:8080`

The application provides a beautiful web interface with the following features:

- **Calculator Form**: Enter mathematical expressions and calculate results
- **Live Results Display**: See calculation results immediately after submission
- **Calculation History**: View all previous calculations with timestamps
- **Search Functionality**: Search through calculation history
- **Delete Operations**: Delete individual calculations or clear all
- **Statistics Dashboard**: View total calculation count
- **Responsive Design**: Works on desktop and mobile devices
- **Modern UI**: Bootstrap 5 with custom styling and animations

### Web Interface Features:

#### Calculator Form
- Input field for mathematical expressions
- Supports: +, -, *, / and parentheses
- Real-time validation and error handling

#### History Management
- View all calculations with expression, result, and timestamp
- Delete individual calculations
- Clear all calculations at once
- Search through calculation history

#### Visual Design
- Modern gradient backgrounds
- Card-based layout with shadows
- Smooth animations and transitions
- Responsive design for all screen sizes

## API Endpoints

### Base URL: `http://localhost:8080/api/v1/calculations`

#### Calculate and Save Expression
```
POST /calculate
Content-Type: application/json

{
  "expression": "8 + 2 - 3"
}
```

#### Get All Calculations
```
GET /
```

#### Get Calculation by ID
```
GET /{id}
```

#### Update Calculation
```
PUT /{id}
Content-Type: application/json

{
  "expression": "10 * 5"
}
```

#### Delete Calculation
```
DELETE /{id}
```

#### Search Calculations
```
GET /search?keyword=add
```

#### Get Statistics
```
GET /stats
```

#### Evaluate Expression (without saving)
```
GET /evaluate?expression=8+2-3
```

## Running the Application

### Option 1: Using Docker (Recommended)

**Prerequisites:**
- Docker installed on your system
- Docker Compose (optional, but recommended)

**Quick Start with Docker Compose:**
```bash
# Clone the repository
git clone https://github.com/beksultanbackdev/calculator.git
cd calculator

# Run the application
docker-compose up -d
```

**Manual Docker Commands:**
```bash
# Build the Docker image
docker build -t calculator-app .

# Run the container
docker run -d -p 8080:8080 --name calculator calculator-app
```

**Access the application:**
- Web Interface: http://localhost:8080
- API: http://localhost:8080/api/v1/calculations
- H2 Console: http://localhost:8080/h2-console

**Docker Commands:**
```bash
# View logs
docker-compose logs -f calculator-app

# Stop the application
docker-compose down

# Rebuild and restart
docker-compose up --build -d

# Check container status
docker-compose ps
```

### Option 2: Using Maven

1. **Build the project:**
```bash
mvn clean install
```

2. **Run the application:**
```bash
mvn spring-boot:run
```

3. **Access the application:**
- Web Interface: http://localhost:8080
- API: http://localhost:8080/api/v1/calculations
- H2 Console: http://localhost:8080/h2-console

## H2 Database Console

- **JDBC URL**: `jdbc:h2:mem:calculator_db`
- **Username**: `sa`
- **Password**: `password`

## Example Usage

### Calculate Expression
```bash
curl -X POST http://localhost:8080/api/v1/calculations/calculate \
  -H "Content-Type: application/json" \
  -d '{"expression": "8 + 2 - 3"}'
```

Response:
```json
{
  "id": 1,
  "expression": "8 + 2 - 3",
  "result": 7.0,
  "createdAt": "2023-12-01T10:30:00",
  "updatedAt": "2023-12-01T10:30:00"
}
```

### Get All Calculations
```bash
curl http://localhost:8080/api/v1/calculations/
```

### Update Calculation
```bash
curl -X PUT http://localhost:8080/api/v1/calculations/1 \
  -H "Content-Type: application/json" \
  -d '{"expression": "10 * 5"}'
```

## Supported Operations

- Addition: `+`
- Subtraction: `-`
- Multiplication: `*`
- Division: `/`
- Parentheses: `()`

## Error Handling

The application provides comprehensive error handling:

- **400 Bad Request**: Invalid expression or missing parameters
- **404 Not Found**: Calculation not found
- **500 Internal Server Error**: Unexpected server errors

Error Response Format:
```json
{
  "timestamp": "2023-12-01T10:30:00",
  "status": 400,
  "error": "Bad Request",
  "message": "Invalid expression: 8 ++ 2",
  "path": "/api/v1/calculations/calculate"
}
```
