package observers;

import observer.NewsObserver;

import java.util.ArrayList;
import java.util.List;

public class EmailNewsletter implements NewsObserver {
    private String newsletterName;
    private List<String> subscribers;

    public EmailNewsletter(String newsletterName) {
        this.newsletterName = newsletterName;
        this.subscribers = new ArrayList<>();
    }

    @Override
    public void update(String news) {
        System.out.println("📧 [" + newsletterName + "] 뉴스레터 준비: " + news);
        prepareNewsletter(news);
    }

    @Override
    public String getName() {
        return newsletterName + " 뉴스레터";
    }

    private void prepareNewsletter(String news) {
        System.out.println("   ✉️ " + subscribers.size() + "명의 구독자에게 이메일 발송 예약");
    }

    public void addSubscriber(String email) {
        subscribers.add(email);
    }
}