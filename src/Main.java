import observers.EmailNewsletter;
import observers.MobileApp;
import observers.NewsWebsite;
import subject.NewsAgency;

public class Main {
    public static void main(String[] args) {
        System.out.println("🗞️ 뉴스 구독 시스템 시작\n");

//        demonstrateBasicObserver();

//        demonstrateDynamicSubscription();

        demonstrateMultipleNewsources();
    }

    private static void demonstrateBasicObserver() {
        System.out.println("=== 1. 기본 Observer 패턴 동작 ===");

        NewsAgency sportsNews = new NewsAgency("스포츠");

        MobileApp sportsApp = new MobileApp("스포츠타임즈");
        NewsWebsite sportsWeb = new NewsWebsite("스포츠닷컴");
        EmailNewsletter sportsNewsletter = new EmailNewsletter("스포츠 위클리");

        sportsNews.addObserver(sportsApp);
        sportsNews.addObserver(sportsWeb);
        sportsNews.addObserver(sportsNewsletter);

        sportsNews.publishNews("한국 축구팀, 월드컵 예선 통과!");

        pause(3000);

        sportsNews.publishNews("올림픽 수영 신기록 달성!");

        System.out.println("\n" + "=".repeat(50) + "\n");
    }

    private static void demonstrateDynamicSubscription() {
        System.out.println("=== 2. 동적 구독/해지 ===");

        NewsAgency techNews = new NewsAgency("기술");

        // 초기 구독자
        MobileApp techApp = new MobileApp("테크크런치");
        NewsWebsite techWeb = new NewsWebsite("테크뉴스");

        techNews.addObserver(techApp);
        techNews.addObserver(techWeb);

        // 첫 번째 뉴스 발행
        techNews.publishNews("새로운 AI 모델 GPT-5 발표!");

        pause(2000);

        // 런타임에 새로운 구독자 추가
        EmailNewsletter techNewsletter = new EmailNewsletter("테크 데일리");
        techNews.addObserver(techNewsletter);

        // 두 번째 뉴스 발행 (새로운 구독자도 받음)
        techNews.publishNews("양자 컴퓨터 상용화 임박!");

        pause(2000);

        // 구독자 제거
        techNews.removeObserver(techWeb);

        // 세 번째 뉴스 발행 (제거된 구독자는 받지 않음)
        techNews.publishNews("메타버스 플랫폼 대규모 업데이트!");

        System.out.println("\n" + "=".repeat(50) + "\n");
    }

    private static void demonstrateMultipleNewsources() {
        System.out.println("=== 3. 다중 뉴스 소스 ===");

        // 여러 뉴스 소스 생성
        NewsAgency politicsNews = new NewsAgency("정치");
        NewsAgency economyNews = new NewsAgency("경제");

        // 종합 뉴스 앱 (여러 소스 구독)
        MobileApp comprehensiveApp = new MobileApp("종합뉴스");

        // 여러 뉴스 소스를 구독
        politicsNews.addObserver(comprehensiveApp);
        economyNews.addObserver(comprehensiveApp);

        // 전문 Observer들
        NewsWebsite politicsWeb = new NewsWebsite("정치포커스");
        NewsWebsite economyWeb = new NewsWebsite("경제타임즈");

        politicsNews.addObserver(politicsWeb);
        economyNews.addObserver(economyWeb);

        // 각각 뉴스 발행
        politicsNews.publishNews("국회 예산안 가결!");
        pause(500);

        economyNews.publishNews("주가지수 사상 최고치 경신!");
        pause(500);

        politicsNews.publishNews("새로운 정책 발표 예정!");

        System.out.println("📊 종합뉴스 앱은 모든 카테고리의 뉴스를 받았습니다!");
    }

    private static void pause(int milliseconds) {
        try {
            Thread.sleep(milliseconds);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}