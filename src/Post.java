public class Post {
    private int postId;
    private String author;
    private String content;
    private int likes;

    public Post(int postId, String author, String content, int likes){
        this.postId = postId;
        this.author = author;
        this.content = content;
        this.likes = likes;
    }
    public void displayPost(){
        System.out.println("Post ID: " + postId);
        System.out.println("Author: " + author);
        System.out.println("Content: " + content);
        System.out.println("Likes: " + likes);
    }
    public void likePost(){
        likes++;
    }
    public int getPostId(){
        return postId;
    }
    public String getAuthor(){
        return author;
    }
    public String getContent(){
        return content;
    }
    public int getLikes(){
        return likes;
    }
    public void setPostId(int postId){
        this.postId = postId;
    }
    public void setContent(String content) {
        this.content = content;
    }

    public void setLikes(int likes) {
        this.likes = likes;
    }
    @Override
    public String toString() {
        return "Post ID: " + postId +
                ", Author: " + author +
                ", Content: " + content +
                ", Likes: " + likes;
    }
    @Override
    public boolean equals(Object obj) {

        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Post post = (Post) obj;

        return postId == post.postId;
    }
    @Override
    public int hashCode() {
        return Integer.hashCode(postId);
    }
}
