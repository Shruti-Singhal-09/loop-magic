Loop Magic — Handmade Crochet E-Commerce Store
A full-stack e-commerce web application built with Java Spring Boot, allowing users to browse and purchase handmade crochet products. The application includes a complete customer-facing storefront and a secure admin dashboard for managing products, orders, and users.

🚀 Features
Customer Side

Browse product catalog with search functionality
View product details
Add to cart and checkout
Register and login with email-based authentication
View order history and order details

Admin Side

Secure admin dashboard (role-based access)
Add, edit, and soft-delete products
View and manage all orders and users


🛠️ Tech Stack
LayerTechnologyBackendJava 17, Spring BootSecuritySpring Security, BCryptDatabaseMySQL, Spring Data JPA / HibernateFrontendThymeleaf, Bootstrap 5Build ToolMaven

📁 Project Structure
src/
├── main/
│   ├── java/com/ecommerce/shop/
│   │   ├── config/          # Spring Security configuration
│   │   ├── controller/      # MVC Controllers (Admin, Auth, Cart, etc.)
│   │   ├── model/           # Entity classes (User, Product, Order, etc.)
│   │   ├── repository/      # JPA Repositories
│   │   └── service/         # Business logic layer
│   └── resources/
│       ├── templates/       # Thymeleaf HTML templates
│       │   ├── admin/       # Admin dashboard pages
│       │   └── *.html       # Customer-facing pages
│       └── static/          # CSS, JS, images

⚙️ Setup & Run Locally
Prerequisites

Java 17+
MySQL
Maven

Steps

Clone the repository

bashgit clone https://github.com/Shruti-Singhal-09/loop-magic.git
cd loop-magic

Create the database

sqlCREATE DATABASE ecommerce_shop;

Configure application.properties

Create src/main/resources/application.properties and add:
propertiesspring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_shop
spring.datasource.username=your_mysql_username
spring.datasource.password=your_mysql_password
spring.jpa.hibernate.ddl-auto=update

Run the application

bash./mvnw spring-boot:run

Open your browser and go to http://localhost:8080


🔐 Default Admin Access
To access the admin dashboard, register a user and manually update their role in the database:
sqlUPDATE users SET role = 'ADMIN' WHERE email = 'your@email.com';
Then visit http://localhost:8080/admin/dashboard

👩‍💻 Developed By
Shruti Singhal
BCA Final Year — Maharshi Dayanand University
[LinkedIn](https://www.linkedin.com/in/shrutisinghal09) | [GitHub](https://github.com/Shruti-Singhal-09)
