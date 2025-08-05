# MyProject - HR Management Web Application

## Overview

MyProject is a Java-based web application for managing employees, departments, and evaluations within an organization. It is built using Jakarta EE (Servlets, JSP) and follows a typical MVC architecture.

## Features

- Employee management (add, modify, delete, list)
- Department management (add, modify, delete, list)
- Employee evaluation management
- Authentication and session management
- REST API endpoints (via Jersey)
- Web interface (JSP)

## Project Structure

```
.
├── src/
│   └── main/
│       ├── java/
│       │   └── com/hr/
│       │       ├── servlets/
│       │       ├── filters/
│       │       └── data/
│       └── webapp/
│           ├── WEB-INF/
│           │   └── web.xml
│           └── *.jsp
├── lib/
│   └── (Jakarta EE JARs)
├── build/
│   └── classes/
├── .settings/
├── .classpath
├── .project
└── README.md
```

## Getting Started

### Prerequisites

- Java 17+
- Apache Tomcat 10+
- Jakarta EE libraries (provided in `lib/`)
- Maven or manual build setup

### Setup

1. **Clone the repository**
2. **Import the project** into Eclipse or your preferred IDE as a Dynamic Web Project.
3. **Configure Tomcat** as the target runtime.
4. **Build the project** (Eclipse will compile automatically if set up).
5. **Deploy to Tomcat** and start the server.

### Access

- Web UI: `http://localhost:8080/MyProject/`
- Login page: `/login.jsp`
- REST API: `/api/*`

## Configuration

- Servlets and filters are configured in [`src/main/webapp/WEB-INF/web.xml`](src/main/webapp/WEB-INF/web.xml).
- Authentication is handled by [`com.hr.filters.AuthFilter`](src/main/java/com/hr/filters/AuthFilter.java).
- Main servlets:
  - [`com.hr.servlets.EmployeServlet`](src/main/java/com/hr/servlets/EmployeServlet.java)
  - [`com.hr.servlets.DepartementServlet`](src/main/java/com/hr/servlets/DepartementServlet.java)
  - [`com.hr.servlets.EvaluationServlet`](src/main/java/com/hr/servlets/EvaluationServlet.java)
  - [`com.hr.servlets.AuthServlet`](src/main/java/com/hr/servlets/AuthServlet.java)

## License

This project is for educational purposes.

---

*For more details, see the source code and [src/main/webapp/WEB-INF/web.xml](src/main/webapp/WEB-INF/web.xml)