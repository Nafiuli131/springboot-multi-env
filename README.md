```markdown
Spring Boot Multi-Environment Setup

A simple Spring Boot project demonstrating multi-environment configuration:

Development: H2 in-memory database  
Production: MySQL database  

Tables are auto-created from JPA entities  
Optional initial data can be loaded using data.sql  
```
How to Run
```

Development (H2)  
```

mvn spring-boot\:run -Dspring-boot.run.profiles=dev

```

Production (MySQL)  
```

mvn spring-boot\:run -Dspring-boot.run.profiles=prod

```

Notes

H2 is used for quick development and testing  
MySQL is used for production  
Switching environments is done via Spring Profiles (dev or prod)
```
