package observers;

import observer.NewsObserver;

public class NewsWebsite implements NewsObserver {
    private String websiteName;

    public NewsWebsite(String websiteName) {
        this.websiteName = websiteName;
    }

    @Override
    public void update(String news) {
        System.out.println("🌐 [" + websiteName + "] 웹사이트 업데이트: " + news);
        updateWebpage(news);
    }

    @Override
    public String getName() {
        return websiteName + " 웹사이트";
    }

    private void updateWebpage(String news) {
        System.out.println("   📄 메인페이지에 뉴스 게시됨");
    }
}