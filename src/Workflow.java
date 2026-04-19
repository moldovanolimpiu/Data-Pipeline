import Services.*;

import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Workflow {

    private final IngestService ingestService = new IngestService();
    private final AnalysisService analysisService = new AnalysisService();
    private final VisualsService visualsService = new VisualsService();
    private final AudioTextService audioTextService = new AudioTextService();
    private final ComplianceService complianceService = new ComplianceService();
    private final PackagingService packagingService = new PackagingService();

    public void doWork(State state, String filePath) throws InterruptedException, IOException {

        switch(state){
            case UPLOAD_DONE -> {
                ingestService.formatValidation();
                ingestService.integrityCheck();
            }
            case INGEST_DONE -> {
                ExecutorService executor = Executors.newFixedThreadPool(3);

                executor.submit(() -> {
                    try {
                        analysisService.detectIntroOutro();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });
                executor.submit(() -> {
                    try {
                        analysisService.creditRoller();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });
                executor.submit(() -> {
                    try {
                        analysisService.sceneIndexer();
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                });

                executor.shutdown();
                executor.awaitTermination(1, TimeUnit.MINUTES);


            }

            case ANALYSE_DONE -> {

                visualsService.sceneComplexityAnalyzer(filePath);
                visualsService.transcoder(filePath);
                visualsService.spriteGenerator(filePath);
            }

            case AUDIOTEXT_DONE -> {
                audioTextService.speechToText();
                audioTextService.translateToLanguages();
                audioTextService.aiDubber();
            }

            case COMPLIANCE_DONE -> {
                complianceService.safetyScanner();
                complianceService.regionBrand();
            }

            case PACKAGING_DONE -> {
                packagingService.DRMWrapper();
                packagingService.buildManifest();
            }

            case COMPLETED -> {
                System.out.println("Completed");
            }

            default -> {
                System.out.println("Invalid state");
            }
        }
    }
}
