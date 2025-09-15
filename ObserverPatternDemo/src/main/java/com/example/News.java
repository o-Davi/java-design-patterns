package main.java.com.example;

public class News {
    private String title;
    private String category;

    public News(String title, String category) {
        this.title = title;
        this.category = category;
    }

    public String getTitle() {
        return title;
    }

    public String getCategory() {
        return category;
    }
}
