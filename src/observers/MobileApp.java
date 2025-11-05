package observers;

import observer.NewsObserver;

public class MobileApp implements NewsObserver {
    private String appName;

    public MobileApp(String appName) {
        this.appName = appName;
    }

    @Override
    public void update(String news) {
        System.out.println("📱 [" + appName + "] 푸시 알림: " + news);
        sendPushNotification(news);
    }

    @Override
    public String getName() {
        return appName + " 모바일앱";
    }

    private void sendPushNotification(String news) {
        System.out.println("   💬 푸시 알림 전송됨");
    }
}