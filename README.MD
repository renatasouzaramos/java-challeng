# employee-jdbc-demo

Projeto exemplo multicamadas (Controller → Service → Repository) usando Spring Boot + JDBC (H2).

### Rodar
- Java 11+, Maven
- `mvn spring-boot:run`
- H2 console: http://localhost:8080/h2-console  (jdbc:h2:mem:employees)

### Endpoints
- POST /employees  (criar)
- GET /employees/filtered?minAge=30&minSalary=3000
- GET /employees
