package main.java.com.example;

public class NewsFactory {
    public static News createNews(String title, String category) {
        return new News(title, category);
    }
}
