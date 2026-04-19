package Services;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class PackagingService {
    public void DRMWrapper(){
        System.out.println("Encrypting Streamable assets...");
        System.out.println("Streamable assets encrypted");
    }
    public void buildManifest() throws IOException {
        System.out.println("Building Manifest...");

        String manifest =
                "{\n" +
                        "  \"title\": \"Escape From Tarkov - Story Trailer\",\n" +
                        "  \"video\": {\n" +
                        "    \"h264\": [\n" +
                        "      {\"res\": \"4k\", \"path\": \"video/h264/4k_h264.mp4\"},\n" +
                        "      {\"res\": \"1080p\", \"path\": \"video/h264/1080p_h264.mp4\"},\n" +
                        "      {\"res\": \"720p\", \"path\": \"video/h264/720p_h264.mp4\"}\n" +
                        "    ],\n" +
                        "    \"vp9\": [\n" +
                        "      {\"res\": \"4k\", \"path\": \"video/vp9/4k_vp9.webm\"}\n" +
                        "      {\"res\": \"1080p\", \"path\": \"video/vp9/1080p_vp9.webm\"}\n" +
                        "      {\"res\": \"720p\", \"path\": \"video/vp9/720p_vp9.webm\"}\n" +
                        "    ],\n" +
                        "    \"hevc\": [\n" +
                        "      {\"res\": \"4k\", \"path\": \"video/hevc/4k_hevc.mkv\"}\n" +
                        "      {\"res\": \"1080p\", \"path\": \"video/hevc/1080p_hevc.mkv\"}\n" +
                        "      {\"res\": \"720p\", \"path\": \"video/hevc/720p_hevc.mkv\"}\n" +
                        "    ]\n" +
                        "  },\n" +
                        "  \"images\": {\n" +
                        "    \"sprite_map\": \"images/sprite_map.jpg\",\n" +
                        "    \"thumbnails\": \"images/thumbnails/\"\n" +
                        "  },\n" +
                        "  \"text\": {\n" +
                        "    \"en\": \"text/source_transcript.txt\",\n" +
                        "    \"ro\": \"text/source_transcript_ro.txt\",\n" +
                        "    \"ru\": \"text/source_transcript_ru.txt\"\n" +
                        "  },\n" +
                        "  \"metadata\": {\n" +
                        "    \"scene_analysis\": \"metadata/scene_analysis.json\"\n" +
                        "  }\n" +
                        "}";

        String filePath = "./movie_101/manifest.json";

        File file = new File(filePath);
        Files.writeString(file.toPath(),manifest);

        System.out.println("Manifest generated");
    }
}
