package main.java.com.example;

import java.util.ArrayList;
import java.util.List;

public class NewsSubject {
    private static NewsSubject instance;
    private List<Observer> observers = new ArrayList<>();

    private NewsSubject() {}

    public static NewsSubject getInstance() {
        if (instance == null) {
            instance = new NewsSubject();
        }
        return instance;
    }

    public void subscribe(Observer observer) {
        observers.add(observer);
    }

    public void unsubscribe(Observer observer) {
        observers.remove(observer);
    }

    public void notifyObservers(News news) {
        for (Observer observer : observers) {
            observer.update(news);
        }
    }

    public void addNews(News news) {
        System.out.println("Nova notícia publicada [" + news.getCategory() + "]: " + news.getTitle());
        notifyObservers(news);
    }

    public void unsubscribeIfExists(String name) {
        Observer toRemove = null;
        for (Observer observer : observers) {
            if (observer instanceof User && ((User) observer).getName().equals(name)) {
                toRemove = observer;
                break;
            }
        }
        if (toRemove != null) {
            unsubscribe(toRemove);
            System.out.println("Usuário " + name + " removido!");
        } else {
            System.out.println("Usuário não encontrado!");
        }
    }

}
