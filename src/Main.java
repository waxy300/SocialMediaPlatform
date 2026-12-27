


public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Social Media Platform!");


        Profile user1 = new Profile(1, "alex", "Alex Smith", 150);
        Profile user2 = new Profile(2, "john", "John Brown", 230);
        Profile user3 = new Profile(3, "mike", "Mike Wilson", 100);


        Post post1 = new Post(1, "alex", "Hello everyone!", 10);
        Post post2 = new Post(2, "john", "My first post!", 25);
        Post post3 = new Post(3, "mike", "Learning Java!", 50);
        VideoPost video1 = new VideoPost(
                4, "alex", "My first video!", 100, 120
        );

        video1.displayPost();

        SocialNetwork network = new SocialNetwork();
        network.addPost(video1);


        network.addUser(user1);
        network.addUser(user2);
        network.addUser(user3);


        network.addPost(post1);
        network.addPost(post2);
        network.addPost(post3);
        System.out.println("\nSearch Results for Alex:");
        network.searchPostsByAuthor("alex");

        System.out.println("\nAll Posts");
        network.displayAllPosts();
        System.out.println("\nSearch Results for Alex:");
        network.searchPostsByAuthor("alex");
        System.out.println("\nPosts with at least 20 likes:");
        network.filterPostsByLikes(20);
        System.out.println("\nPosts sorted by likes:");
        network.sortPostsByLikes();

        System.out.println("\nNetwork Statistics");
        network.displayStatistics();


        System.out.println("\n User Profile");
        user1.displayProfile();
        user2.displayProfile();
        user3.displayProfile();

        System.out.println("\n User Posts");
        post1.displayPost();
        post2.displayPost();
        post3.displayPost();

        System.out.println("\n Network Statistics");
        network.displayStatistics();
        System.out.println(post1);
        Post testPost = new Post(1, "alex", "Hello!", 10);

        System.out.println(post1.equals(testPost));
        System.out.println(post1.hashCode());
        System.out.println(testPost.hashCode());
        Post polymorphicPost = new VideoPost(
                5, "john", "Polymorphism test!", 75, 90
        );

        polymorphicPost.displayPost();
    }
}
