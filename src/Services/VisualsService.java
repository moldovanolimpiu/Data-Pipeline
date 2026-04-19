package Services;

import java.io.*;

public class VisualsService {

    public void sceneComplexityAnalyzer(String filePath) throws IOException, InterruptedException {
        System.out.println("Analyzing scene complexity...");

        String jsonPath = "./movie_101/metadata/scene_analysis.json";


        ProcessBuilder pb = new ProcessBuilder(
                "ffprobe",
                "-v", "error",
                "-select_streams", "v:0",
                "-show_entries", "stream=width,height,bit_rate,r_frame_rate,duration",
                "-of", "json",
                filePath
        );


        Process process = pb.start();



        BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream())
        );

        String line;
        StringBuilder output = new StringBuilder();

        while ((line = reader.readLine()) != null) {
            output.append(line).append("\n");
        }

        File file = new File(jsonPath);
        File parentDir = file.getParentFile();

        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        int exitCode = process.waitFor();
        try(FileWriter fw = new FileWriter(file)) {
            fw.write(output.toString());

        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        System.out.println("Exit code: " + exitCode);
        System.out.println("Output:\n" + output);
    }



    public void transcoder(String filePath) throws IOException, InterruptedException {
        System.out.println("Generating formats...");

        String h264path = "./movie_101//video/h264/blank";
        String vp9path = "./movie_101/video/vp9/blank";
        String hevcpath = "./movie_101/video/hevc/blank";
        File file = new File(h264path);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }
        file = new File(vp9path);
        parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }
        file = new File(hevcpath);
        parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        h264path = "./movie_101/video/h264/";
        vp9path = "./movie_101/video/vp9/";
        hevcpath = "./movie_101/video/hevc/";

        String[] resolutions = {"3840:2160","1920:1080","1280:720"};
        String[] names = {"4k_","1080p_","720p_"};
        String[] formats1= {"h264","vp9","hevc"};
        String[] formats2= {"mp4","webm","mkv"};

        String outputPath;
        int i,j;
        for(i = 0; i < resolutions.length; i++){
            for(j = 0; j < formats1.length; j++){
                ProcessBuilder pb;

                if(formats1[j].equals("h264")){
                    outputPath = h264path + names[i] + formats1[j] + "." + formats2[j];
                    System.out.println(outputPath);
                    pb = new ProcessBuilder(
                            "ffmpeg",
                            "-i", filePath,
                            "-vf", "scale=" + resolutions[i],
                            "-c:v", "libx264",
                            "-crf", "23",
                            "-preset", "fast",
                            "-c:a", "aac",
                            outputPath
                    );
                }

                else if(formats1[j].equals("vp9")){
                    outputPath = vp9path + names[i] + formats1[j] + "." + formats2[j];
                    System.out.println(outputPath);
                    pb = new ProcessBuilder(
                            "ffmpeg",
                            "-i", filePath,
                            "-vf", "scale=" + resolutions[i],
                            "-c:v", "libvpx-vp9",
                            "-crf", "32",
                            "-b:v", "0",
                            "-c:a", "libopus",
                            outputPath
                    );

                }
                else{
                    outputPath = hevcpath + names[i] + formats1[j] + "." + formats2[j];
                    System.out.println(outputPath);
                    pb = new ProcessBuilder(
                            "ffmpeg",
                            "-i", filePath,
                            "-vf", "scale=" + resolutions[i],
                            "-c:v", "libx265",
                            "-crf", "28",
                            "-preset", "fast",
                            "-c:a", "aac",
                            outputPath
                    );
                }

                Process process = pb.inheritIO().start();
                process.waitFor();
            }
        }



        System.out.println("Formats generated");
    }

    public void spriteGenerator(String filePath) throws IOException, InterruptedException {
        System.out.println("Generating sprite images...");

        String outputPath = "./movie_101/images/thumbnails/sprite.jpg";
        File file = new File(outputPath);
        File parentDir = file.getParentFile();
        if (parentDir != null && !parentDir.exists()) {
            parentDir.mkdirs();
        }

        outputPath = "./movie_101/images/sprite_map.jpg";
        ProcessBuilder pb = new ProcessBuilder(
                "ffmpeg",
                "-i", filePath,
                "-y",
                "-vf", "fps=0.3,scale=320:-1,tile=8x8",
                "-frames:v", "1",
                outputPath
        );
        pb.redirectErrorStream(true);
        Process p = pb.inheritIO().start();
        p.waitFor();

        outputPath = "./movie_101/images/thumbnails/thumb_%04d.jpg";

        pb = new ProcessBuilder(
                "ffmpeg",
                "-y",
                "-i", filePath,
                "-vf", "fps=0.3,scale=640:-1",
                "./movie_101/images/thumbnails/thumb_%04d.jpg"
        );

        pb.redirectErrorStream(true);
        p = pb.inheritIO().start();
        p.waitFor();





        System.out.println("Sprite generated at: " + outputPath);
    }


}
