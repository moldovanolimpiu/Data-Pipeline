package Services;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class AudioTextService {

    public void speechToText() throws IOException {
        System.out.println("Generating Speech-To-Text log...");
        String inputPath = "./movie/transcript.txt";
        String outputPath = "./movie_101/text/source_transcript.txt";
        File inputFile = new File(inputPath);
        File outputFile = new File(outputPath);
        outputFile.getParentFile().mkdirs();
        String content = Files.readString(inputFile.toPath());
        Files.write(outputFile.toPath(), content.getBytes());



        System.out.println("Generated Speech-To-Text");
    }

    public void translateToLanguages() throws IOException {
        System.out.println("Translating to Romanian...");
        String inputPath;
        String outputPath;

        inputPath = "./movie/transcript_ro.txt";
        outputPath = "./movie_101/text/source_transcript_ro.txt";
        File inputFile = new File(inputPath);
        File outputFile = new File(outputPath);
        outputFile.getParentFile().mkdirs();
        String content = Files.readString(inputFile.toPath());
        Files.write(outputFile.toPath(), content.getBytes());

        System.out.println("Translating to Russian...");
        inputPath = "./movie/transcript_ru.txt";
        outputPath = "./movie_101/text/source_transcript_ru.txt";
        inputFile = new File(inputPath);
        outputFile = new File(outputPath);
        outputFile.getParentFile().mkdirs();
        content = Files.readString(inputFile.toPath());
        Files.write(outputFile.toPath(), content.getBytes());



        System.out.println("Translated");
    }

    public void aiDubber(){
        System.out.println("Dubbing to Romanian...");
        System.out.println("Dubbing to Russian...");
        System.out.println("Dubbed");
    }
}
