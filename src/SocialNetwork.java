public class SocialNetwork {

    private String networkName;
    private int totalUsers;
    private int totalPosts;

    public SocialNetwork(){
        networkName = "Social Media Platform";
        totalUsers = 100;
        totalPosts = 250;
    }

    public void displayStatistics(){
        System.out.println("Network Name: " + networkName);
        System.out.println("Total Users: " + totalUsers);
        System.out.println("Total Posts: " + totalPosts);
    }
    public String getNetworkName(){
        return networkName;
    }
    public int getTotalUser(){
        return totalUsers;
    }
    public int getTotalPosts(){
        return totalPosts;
    }

    public void setNetworkName(String networkName) {
        this.networkName = networkName;
    }

    public void setTotalUser(int totalUser) {
        this.totalUsers = totalUser;
    }

    public void setTotalPosts(int totalPosts) {
        this.totalPosts = totalPosts;
    }
}

