The MyProfile service is a Java Spring Boot application exposing a single API endpoint to retrieve profile information. It is deployed on the Railway cloud platform.



## Detail Value
Deployed Hostname	https://myprofile-production-0503.up.railway.app/me

Endpoint URL	https://myprofile-production-0503.up.railway.app/profile/me

HTTP Method	GET

Purpose	Retrieves a JSON object containing user profile data.


## **Features**

Built with Spring Boot (Java)

Returns user data and a fun fact

Hosted online for public access





## **Tech Stack**

Language: Java

Framework: Spring Boot

Build Tool: Maven

Hosting: Railway (Free Tier)


## **Dependencies**
The main dependencies used in this project include:

- **spring-boot-starter-web** → for building RESTful APIs
- **spring-boot-starter-test** → for testing (optional)
- **lombok** → for reducing boilerplate code (optional)
- **jackson-databind** → for JSON serialization/deserialization
You can find all dependencies in the pom.xml file.






## **Local Setup Instructions**
Follow these steps to clone the repository and run the application on your local machine.

Prerequisites
Git: For cloning the repository.

Java Development Kit (JDK): Version 17 or higher (matching the version used for deployment).

Maven 



1. Clone the Repository:

2. git clone https://github.com/a-ndi/MyProfile
3. cd MyProfile
4. Install Dependencies and Build: The following commands will download dependencies and compile the project (creating a runnable .jar file).
 [mvn clean install]
5. Visit http://localhost:8081/me









<img width="1023" height="383" alt="image" src="https://github.com/user-attachments/assets/f978147d-643f-4027-9471-97d6fb6c6186" />


