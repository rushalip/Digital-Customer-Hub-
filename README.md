Project name--  Digital Customer Hub

Technologies used--  Java, Spring Boot, Hibernate, JPA, MYSQL, REST, POSTMAN, MAVEN.

Project description--  This application is used to interact with banking system digitally. 
The process is completely digitized and customer (Individuals, Corporate) do not need to go to bank, 
they are able to become customer remotely with same security by open the account online through this application.

How to run the project--  
OPTION 1: Run Using IntelliJ / Eclipse (Recommended)


🔹 Step 1: Install Required Software
Make sure you have:
✔ Java 17 (or 11)
✔ MySQL installed
✔ IntelliJ IDEA or Eclipse
✔ Maven (usually comes with IDE)


🔹 Step 2: Setup Database
Open MySQL
Create database:

CREATE DATABASE digital_customer_hub;

Check your application.properties file

Make sure it has correct DB config:

spring.datasource.url=jdbc:mysql://localhost:3306/digital_customer_hub
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update

⚠️ Replace username/password correctly.


🔹 Step 3: Open Project in IDE
Open IntelliJ / Eclipse
Click Open Project
Select your project folder
Wait for Maven dependencies to download

🔹 Step 4: Run Application
Find main class:
DigitalCustomerHubApplication.java
Right click → Run
OR click ▶ Run button


🔹 Step 5: Check If Running
If successful, you will see:

Tomcat started on port 8080

Now open browser:

http://localhost:8080


✅ OPTION 2: Run Using Command Line
Go to project folder:
cd Digital-Customer-Hub

Then run:
mvn spring-boot:run

OR

./mvnw spring-boot:run


✅ Test APIs


Open Postman

Test example:
POST
http://localhost:8080/customer/create
GET
http://localhost:8080/customer/{id}
