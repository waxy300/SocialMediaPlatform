import java.util.ArrayList;
import java.util.Collections;
public class SocialNetwork {

    private String networkName;

    private ArrayList<Post> posts;
    private ArrayList<Profile> profiles;

    public SocialNetwork() {
        networkName = "Social Media Platform";
        this.posts = new ArrayList<>();
        this.profiles = new ArrayList<>();

    }

    public void addUser(Profile profile) {
        profiles.add(profile);
    }

    public void addPost(Post post) {
        posts.add(post);
    }

    public void displayAllPosts() {
        for (Post post : posts) {
            post.displayPost();
        }
    }
    public void searchPostsByAuthor(String author) {

        for (Post post : posts) {

            if (post.getAuthor().equalsIgnoreCase(author)) {
                post.displayPost();
            }

        }
    }
    public void filterPostsByLikes(int minLikes) {
        for (Post post : posts) {
            if (post.getLikes() >= minLikes) {
                post.displayPost();
            }
        }
    }
    public void sortPostsByLikes() {
        Collections.sort(posts, (post1, post2) ->
                Integer.compare(post2.getLikes(), post1.getLikes()));

        displayAllPosts();
    }
    public void displayAllProfiles() {
        for (Profile profile : profiles) {
            profile.displayProfile();
        }
    }

    public int getTotalUsers() {
        return profiles.size();
    }


    public void displayStatistics() {
        System.out.println("Network Name: " + networkName);
        System.out.println("Total Users: " + getTotalUsers());
        System.out.println("Total Posts: " + getTotalPosts());
    }

    public String getNetworkName() {
        return networkName;
    }


    public int getTotalPosts() {
        return posts.size();
    }

    public void setNetworkName(String networkName) {
        this.networkName = networkName;
    }
}



