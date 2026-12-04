package it.aulab.progetto_blog.dtos;

public class CommentDto {
    private Long id;
    private String email;
    private String body;
    private String date;
    private Long postId;
    private String postTitle;

    public CommentDto() {
    }

    public CommentDto(Long id, String email, String body, String date, Long postId, String postTitle) {
        this.id = id;
        this.email = email;
        this.body = body;
        this.date = date;
        this.postId = postId;
        this.postTitle = postTitle;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public Long getPostId() {
        return postId;
    }

    public void setPostId(Long postId) {
        this.postId = postId;
    }

    public String getPostTitle() {
        return postTitle;
    }

    public void setPostTitle(String postTitle) {
        this.postTitle = postTitle;
    }
}
