public class VideoPost extends Post {

    private int videoDuration;

    public VideoPost(int postId, String author, String content,
                     int likes, int videoDuration) {

        super(postId, author, content, likes);
        this.videoDuration = videoDuration;
    }

    @Override
    public void displayPost() {
        super.displayPost();
        System.out.println("Video Duration: " + videoDuration + " seconds");
    }
}