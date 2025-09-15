package main.java.com.example;

public class User implements Observer {
    private String name;

    public User(String name) {
        this.name = name;
    }

    @Override
    public void update(News news) {
        System.out.println(name + " recebeu a notícia [" + news.getCategory() + "]: " + news.getTitle());
    }

    public String getName() {
        return name;
    }

}
