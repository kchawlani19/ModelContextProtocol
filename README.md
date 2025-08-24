MCP Support Search Project
This is a Spring Boot WebFlux application that integrates with the StackOverflow API to perform reactive search queries. It allows users to search for StackOverflow posts by providing a query parameter and returns relevant results with titles and links.
📂 Project Structure
~~~
mcpsupport/
 ├── pom.xml
 └── src/main/java/com/example/mcpsupport/
     ├── McpSupportApplication.java
     ├── controller/
     │    └── SearchController.java
     ├── service/
     │    └── QueryService.java
     ├── client/
     │    └── StackOverflowClient.java
     └── dto/
          ├── SearchResult.java
          ├── StackOverflowResponse.java
          └── StackOverflowItem.java
~~~

⚙️ Prerequisites

Java: Version 21
Maven: Latest version
Postman: For testing API endpoints

🛠️ Setup and Installation

1. Clone or copy the project to your local machine.
2. Ensure you have Java 21 and Maven installed.
3. Navigate to the project directory : `cd mcpsupport`


4. Build the project: `mvn clean install`



▶️ Running the Application
Run the Spring Boot application using:
`mvn spring-boot:run`

The application will start on http://localhost:8080.
🧪 Testing with Postman
Endpoint
Send a GET request to:
~~~
GET http://localhost:8080/api/search?query=spring%20boot%20webflux

Example Response
[
  {
    "title": "Spring Boot WebFlux vs Spring MVC",
    "link": "https://stackoverflow.com/questions/12345678"
  },
  {
    "title": "How to use WebClient in Spring Boot WebFlux?",
    "link": "https://stackoverflow.com/questions/23456789"
  }
]
~~~

📦 Dependencies
The project uses the following dependencies (defined in pom.xml):

Spring Boot WebFlux (`spring-boot-starter-webflux`)
Lombok (`lombok`)
Jackson (`jackson-databind`)
Spring Boot Test (`spring-boot-starter-test`)

🔍 Code Overview

`pom.xml`
The Maven configuration includes dependencies for Spring Boot WebFlux, Lombok, Jackson, and testing.

`McpSupportApplication.java`
The main entry point for the Spring Boot application.

`SearchController.java`
Handles HTTP requests at /api/search and delegates to the QueryService.

`QueryService.java`
Processes search queries and transforms StackOverflow API responses into SearchResult DTOs.

`StackOverflowClient.java`
Uses WebClient to make reactive HTTP calls to the StackOverflow API (https://api.stackexchange.com/2.3/search/advanced).

`DTOs`
SearchResult.java: Simplified response with title and link.
StackOverflowResponse.java: Maps the API response containing an array of items.
StackOverflowItem.java: Represents individual StackOverflow post data with title and link.

🛠️ Build and Run
To build and run the project:

Ensure all files are placed in the correct directory structure as shown above.
Run:`mvn spring-boot:run`


Test the endpoint using Postman or any HTTP client with the query parameter (e.g., spring boot webflux).

📝 Notes

The application uses reactive programming with Spring WebFlux for non-blocking API calls.
The StackOverflow API is queried with parameters order=desc, sort=relevance, and site=stackoverflow.
Ensure a stable internet connection for API calls to StackOverflow.
No API key is required for basic StackOverflow API usage, but rate limits apply.
