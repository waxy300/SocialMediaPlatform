public class Profile {
    private int userID;
    private String username;
    private String fullName;
    private int followers;

    public Profile(int userID, String username, String fullName, int followers){
    this.userID = userID;
    this.username = username;
    this.fullName = fullName;
    this.followers = followers;
    }
    public void displayProfile(){

        System.out.println("User ID: " + userID);
        System.out.println("Username: " + username);
        System.out.println("Full Name: " + fullName);
        System.out.println("Followers: " + followers);

    }
    public void follow(){
        followers++;
    }
    public int getUserID(){
        return userID;
    }
    public void setUserId(int userID) {
        this.userID = userID;
    }

    public String getUsername(){
        return username;

    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getFullName() {
        return fullName;
    }

    public void setFullName(String fullName){
    this.fullName = fullName;
    }

    public int getFollowers(){
        return followers;
    }

    public void setFollowers(int followers) {
        this.followers = followers;
    }
}

