package it.aulab.progetto_blog.dtos;

public class PostDto {
    private Long id;
    private String title;
    private String body;
    private String publishDate;
    private Long authorId;
    private String authorName;
    private String authorSurname;
    private int numberOfComments;

    public PostDto() {
    }

    public PostDto(Long id, String title, String body, String publishDate, Long authorId, String authorName, String authorSurname, int numberOfComments) {
        this.id = id;
        this.title = title;
        this.body = body;
        this.publishDate = publishDate;
        this.authorId = authorId;
        this.authorName = authorName;
        this.authorSurname = authorSurname;
        this.numberOfComments = numberOfComments;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getBody() {
        return body;
    }

    public void setBody(String body) {
        this.body = body;
    }

    public String getPublishDate() {
        return publishDate;
    }

    public void setPublishDate(String publishDate) {
        this.publishDate = publishDate;
    }

    public Long getAuthorId() {
        return authorId;
    }

    public void setAuthorId(Long authorId) {
        this.authorId = authorId;
    }

    public String getAuthorName() {
        return authorName;
    }

    public void setAuthorName(String authorName) {
        this.authorName = authorName;
    }

    public String getAuthorSurname() {
        return authorSurname;
    }

    public void setAuthorSurname(String authorSurname) {
        this.authorSurname = authorSurname;
    }

    public int getNumberOfComments() {
        return numberOfComments;
    }

    public void setNumberOfComments(int numberOfComments) {
        this.numberOfComments = numberOfComments;
    }
}
