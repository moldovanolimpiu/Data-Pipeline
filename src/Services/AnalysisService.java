package Services;

public class AnalysisService {

    public void detectIntroOutro() throws InterruptedException {
        System.out.println("Searching for Intro sequence...");
        Thread.sleep(20);
        System.out.println("Found intro sequence");
        System.out.println("Searching for Outro sequence...");
        Thread.sleep(20);
        System.out.println("Found outro sequence");
        System.out.println("Intro/Outro detection completed");
    }

    public void creditRoller() throws InterruptedException {
        System.out.println("Searching for credit roll beginning...");
        Thread.sleep(30);
        System.out.println("Found credit roll beginning");
    }

    public void sceneIndexer() throws InterruptedException {
        System.out.println("Indexing scenes...");
        Thread.sleep(25);
        System.out.println("Found scenes");
    }
}
