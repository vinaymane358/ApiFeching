package com.assignment.apifetcher.repository;


import com.assignment.apifetcher.model.Post;
import com.assignment.apifetcher.model.User;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Repository;
import org.springframework.web.client.RestClient;
import org.springframework.web.client.RestClientException;
import org.springframework.web.server.ResponseStatusException;

import java.util.Collections;
import java.util.List;


@Repository
public class DataRepository {

    private final RestClient restClient;

    // In-memory cache storage (Requirement: Store/cache fetched data)
    private List<Post> postCache = Collections.emptyList();
    private List<User> userCache = Collections.emptyList();

    public DataRepository(RestClient jsonPlaceholderRestClient) {
        this.restClient = jsonPlaceholderRestClient;
    }

  
    public List<Post> getAllPosts() {
        if (!postCache.isEmpty()) {
            System.out.println("--- Using cached posts data ---");
            return postCache;
        }

        try {
            // Fetch data from endpoint 1: /posts
            List<Post> posts = restClient.get()
                    .uri("/posts")
                    .retrieve()
                    // 4xx/5xx handling (Invalid responses/Network failures if the server is up)
                    .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(),
                              (req, res) -> {
                                  throw new ResponseStatusException(
                                          HttpStatus.valueOf(res.getStatusCode().value()),
                                          "Error fetching posts: " + res.getStatusText());
                              })
                    // Successful response parsing (Missing or malformed fields are handled by Spring's converter)
                    .body(new org.springframework.core.ParameterizedTypeReference<List<Post>>() {});

            if (posts == null || posts.isEmpty()) {
                throw new IllegalStateException("API returned an empty or null post list."); // Malformed response/fields
            }

            postCache = posts;
            System.out.println("--- Posts successfully fetched and cached ---");
            return postCache;

        } catch (RestClientException e) {
            // Handles connection timeouts, refused connections, or other network failures.
            System.err.println("NETWORK/CONNECTION FAILURE while fetching posts: " + e.getMessage());
            return Collections.emptyList();
        } catch (Exception e) {
            // Catches other exceptions like IllegalStateException (Malformed fields/empty list)
            System.err.println("GENERAL ERROR while fetching posts: " + e.getMessage());
            return Collections.emptyList();
        }
    }

    // --- User API Fetching and Caching ---

  
    public List<User> getAllUsers() {
        if (!userCache.isEmpty()) {
            System.out.println("--- Using cached users data ---");
            return userCache;
        }

        try {
            // Fetch data from endpoint 2: /users
            List<User> users = restClient.get()
                    .uri("/users")
                    .retrieve()
                    .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(),
                              (req, res) -> {
                                  throw new ResponseStatusException(
                                          HttpStatus.valueOf(res.getStatusCode().value()),
                                          "Error fetching users: " + res.getStatusText());
                              })
                    .body(new org.springframework.core.ParameterizedTypeReference<List<User>>() {});

            if (users == null || users.isEmpty()) {
                throw new IllegalStateException("API returned an empty or null user list.");
            }

            userCache = users;
            System.out.println("--- Users successfully fetched and cached ---");
            return userCache;

        } catch (RestClientException e) {
            System.err.println("NETWORK/CONNECTION FAILURE while fetching users: " + e.getMessage());
            return Collections.emptyList();
        } catch (Exception e) {
            System.err.println("GENERAL ERROR while fetching users: " + e.getMessage());
            return Collections.emptyList();
        }
    }
}