package subject;

import observer.NewsObserver;
import observer.NewsSubject;

import java.util.ArrayList;
import java.util.List;

public class NewsAgency implements NewsSubject {
    private List<NewsObserver> observers;
    private String latestNews;
    private String category;

    public NewsAgency(String category) {
        this.observers = new ArrayList<>();
        this.category = category;
    }

    @Override
    public void addObserver(NewsObserver observer) {
        observers.add(observer);
        System.out.println("📰 " + observer.getName() + "이(가) " + category + " 뉴스를 구독했습니다.");
    }

    @Override
    public void removeObserver(NewsObserver observer) {
        observers.remove(observer);
        System.out.println("📰 " + observer.getName() + "이(가) " + category + " 뉴스 구독을 해지했습니다.");
    }

    @Override
    public void notifyObservers() {
        System.out.println("\n🚨 " + category + " 속보 발생! 모든 구독자에게 알림 전송...");
        for(NewsObserver observer: observers) {
            observer.update(latestNews);
        }
        System.out.println("✅ 모든 구독자에게 알림 완료\n");
    }

    public void publishNews(String news) {
        System.out.println("📝 " + category + " 뉴스 발행: " + news);
        this.latestNews = news;
        notifyObservers();
    }

    public String getLatestNews() { return latestNews; }
    public String getCategory() { return category; }
}