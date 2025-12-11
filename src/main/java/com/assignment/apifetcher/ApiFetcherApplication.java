package com.assignment.apifetcher;



import com.assignment.apifetcher.model.Post;
import com.assignment.apifetcher.service.DataService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.List;
import java.util.Optional;


@SpringBootApplication
public class ApiFetcherApplication implements CommandLineRunner {

    private final DataService dataService;

    public ApiFetcherApplication(DataService dataService) {
        this.dataService = dataService;
    }

    public static void main(String[] args) {
        SpringApplication.run(ApiFetcherApplication.class, args);
    }

    
    @Override
    public void run(String... args) throws Exception {
        System.out.println("\n=======================================================");
        System.out.println(" Assignment: API Data Fetcher - CLI Output");
        System.out.println("=======================================================\n");

        // --- 1. List all items (no filter) ---
        System.out.println("### 1. Listing All Posts (No Filter) ###\n");
        List<Post> allPosts = dataService.listPosts(Optional.empty());
        if (allPosts.isEmpty()) {
            System.out.println(" ERROR: Could not fetch posts data. Check network connection and API status.");
        } else {
            allPosts.stream()
                    .limit(5) // Limit output for clarity
                    .forEach(post -> System.out.printf("[ID: %3d] [User: %3d] %s...\n",
                            post.getId(), post.getUserId(), post.getTitle().substring(0, Math.min(post.getTitle().length(), 40))));
            System.out.printf("... and %d more posts.\n\n", allPosts.size() - 5);
        }

        // --- 2. List items with filtering ---
        System.out.println("### 2. Listing Posts Filtered by User ID = 7 ###\n");
        int filterUserId = 7;
        List<Post> filteredPosts = dataService.listPosts(Optional.of(filterUserId));
        if (filteredPosts.isEmpty() && !allPosts.isEmpty()) {
            System.out.printf("No posts found for User ID %d.\n", filterUserId);
        } else if (!allPosts.isEmpty()) {
            filteredPosts.forEach(post -> System.out.printf("[ID: %3d] [User: %3d] %s...\n",
                    post.getId(), post.getUserId(), post.getTitle().substring(0, Math.min(post.getTitle().length(), 40))));
            System.out.printf("\nTotal posts for User ID %d: %d\n\n", filterUserId, filteredPosts.size());
        }

        // --- 3. Show detailed view for a single item ---
        System.out.println("### 3. Detailed View for Post ID = 42 ###\n");
        int detailPostId = 42;
        Optional<Post> detailPost = dataService.getPostDetails(detailPostId);

        if (detailPost.isPresent()) {
            Post post = detailPost.get();
            System.out.println("----------------------------------------------");
            System.out.printf("Post ID: %d (User ID: %d)\n", post.getId(), post.getUserId());
            System.out.printf("Title: %s\n", post.getTitle());
            System.out.println("----------------------------------------------");
            System.out.printf("Body:\n%s\n", post.getBody());
            System.out.println("----------------------------------------------\n");
        } else {
            System.out.printf(" ERROR: Post with ID %d not found or data fetch failed.\n\n", detailPostId);
        }

        System.out.println("=======================================================\n");
        System.exit(0); // Exit the application once the run method is complete
    }
}
