


public class Main {

    public static void main(String[] args) {

        System.out.println("Welcome to Social Media Platform!");


        Profile user1 = new Profile(1, "alex", "Alex Smith", 150);
        Profile user2 = new Profile(2, "john", "John Brown", 230);
        Profile user3 = new Profile(3, "mike", "Mike Wilson", 100);


        Post post1 = new Post(1, "alex", "Hello everyone!", 10);
        Post post2 = new Post(2, "john", "My first post!", 25);
        Post post3 = new Post(3, "mike", "Learning Java!", 50);


        SocialNetwork network = new SocialNetwork();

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

    }
}
