package com.assignment.apifetcher.service;

import com.assignment.apifetcher.model.Post;
import com.assignment.apifetcher.repository.DataRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class DataService {

    private final DataRepository repository;

    public DataService(DataRepository repository) {
        this.repository = repository;
    }

    
    public List<Post> listPosts(Optional<Integer> userId) {
        List<Post> allPosts = repository.getAllPosts();

        if (allPosts.isEmpty()) {
            return allPosts; // Return empty list if fetch failed
        }

        // Apply filtering logic
        return userId
                .map(id -> allPosts.stream()
                        .filter(post -> id.equals(post.getUserId()))
                        .collect(Collectors.toList()))
                .orElse(allPosts); // Return all posts if no userId filter is present
    }

    /**
     * Shows detailed view for a single post by ID. (Requirement: Show detailed view for a single item by ID)
     * @param id The ID of the post
     * @return An Optional containing the Post, or empty if not found.
     */
    public Optional<Post> getPostDetails(Integer id) {
        // We ensure all data is fetched/cached before searching
        List<Post> allPosts = repository.getAllPosts();

        if (allPosts.isEmpty()) {
            return Optional.empty(); // Return empty if fetch failed
        }

        return allPosts.stream()
                .filter(post -> id.equals(post.getId()))
                .findFirst();
    }
}
