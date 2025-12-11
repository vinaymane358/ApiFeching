## GLOBAL TREND Assignment

This project is a small Spring Boot application designed to fetch, cache, filter, and display data from a public REST API. It fulfills all the requirements of the assignment, including robust error handling and structured output.

## Requirements Fulfilled

* **API Used:** JSONPlaceholder
* **Endpoints Used:** `/posts` (Primary) and `/users` (Secondary)
* **Caching:** Data is cached in-memory within the `DataRepository` class.
* **Output:** Provided via Command Line Interface (CLI) upon application startup.
* **Error Handling:** Implemented for network issues, timeouts, invalid HTTP responses, and data parsing failures.


## 1. Setup and Run Instructions

This application is built using **Java 21** and **Apache Maven**.

## Prerequisites

* Java Development Kit (JDK) 17 or higher
* Apache Maven

## Running the Application

1.  Ensure all source files are correctly placed in the project structure.
2.  Navigate to the project root** directory (where `pom.xml` is located)
3.  Build the application using **mvn clean install**
4.  run the application using **mvn spring-boot:run**

The application will run, execute the data fetching/filtering logic, print the required output to the console, and then terminate (due to the use of `CommandLineRunner`).


## 2. Endpoints Used

The application fetches data from two distinct endpoints provided by the **JSONPlaceholder** service:

| Service | Endpoint | Description | Java Model |

1 JSONPlaceholder | `/posts` | Fetched as the primary resource for listing and detailed views.

2 JSONPlaceholder | `/users` | Fetched to simulate using a second endpoint and is also cached.


## 3. Filters Implemented

The application logic provides list filtering for the `Post` resource.
Method, Resource, Filter Parameter, Description 

|`listPosts` | `Post` | `userId` (Integer) | Filters the list to show only posts written by a specific user ID. |

| `getPostDetails` | `Post` | `id` (Integer) | Provides a detailed view for a single item by its unique Post ID. |

## 4. Error Handling and Assumptions

## Error Handling

| Issue | Implementation Location | Mechanism Used |

| **Network Failures / Timeouts** | `ApiConfig.java` / `DataRepository.java` | Configured a **5-second connect/read timeout** on the `RestClient` and handled by catching `RestClientException`. |
| **Invalid HTTP Responses** | `DataRepository.java` | Uses `RestClient.retrieve().onStatus(...)` to map 4xx/5xx errors to a `ResponseStatusException`. |
| **Missing/Malformed Fields** | `DataRepository.java` | Explicit check for `null` or empty list response, throwing `IllegalStateException` if data is invalid/empty. |
| **Non-existent ID** | `DataService.java` | `getPostDetails` returns an empty `Optional` if the requested ID is not found in the cached data. |

### Assumptions and Notes

1.  **Caching Strategy:** The application uses simple **in-memory caching** (a `List<Post>` and `List<User>` held in the `DataRepository` class). Data is only fetched once per application run.
2.  **Output Format:** The requirement for "clean output" is implemented as formatted console logs (CLI output) using Spring Boot's `CommandLineRunner`.
3.  **Lombok:** The project uses Lombok (`@Data`, `@NoArgsConstructor`, etc.) to reduce boilerplate code in the model classes.