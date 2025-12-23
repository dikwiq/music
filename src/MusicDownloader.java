import java.io.*;
import java.net.*;
import java.nio.channels.*;
import java.util.*;

public class MusicDownloader {

    public static void main(String[] args) {
        System.out.println("=== Программа загрузки музыки ===");

        String sourceFile = "urls.txt";
        String musicFolder = "music/";

        createUrlFile(sourceFile);
        createDirectory(musicFolder);

        List<String> urls = getUrlsFromFile(sourceFile);

        for (int index = 0; index < urls.size(); index++) {
            String url = urls.get(index);
            System.out.println("Загрузка " + (index + 1) + " из " + urls.size() + ": " + url);

            String filePath = musicFolder + "track_" + (index + 1) + ".mp3";
            downloadFile(url, filePath);
        }

        System.out.println("=== Загрузка завершена ===");
    }

    private static void createUrlFile(String fileName) {
        File file = new File(fileName);
        if (!file.exists()) {
            try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {
                writer.println("# Пример ссылок для скачивания:");
                writer.println("https://www.soundhelix.com/examples/mp3/SoundHelix-Song-1.mp3");
                writer.println("https://www.soundhelix.com/examples/mp3/SoundHelix-Song-2.mp3");
                writer.println("https://www.soundhelix.com/examples/mp3/SoundHelix-Song-3.mp3");
            } catch (IOException e) {
                System.out.println("Ошибка создания файла: " + e.getMessage());
            }
        }
    }

    private static void createDirectory(String path) {
        File dir = new File(path);
        if (!dir.exists()) {
            dir.mkdirs();
            System.out.println("Создана директория: " + path);
        }
    }

    private static List<String> getUrlsFromFile(String fileName) {
        List<String> urlList = new ArrayList<>();

        try {
            Scanner fileScanner = new Scanner(new File(fileName));

            while (fileScanner.hasNextLine()) {
                String line = fileScanner.nextLine().trim();
                if (!line.isEmpty() && !line.startsWith("#")) {
                    urlList.add(line);
                }
            }
            fileScanner.close();

            System.out.println("Найдено ссылок: " + urlList.size());

        } catch (FileNotFoundException e) {
            System.out.println("Файл " + fileName + " не найден");
        }

        return urlList;
    }

    private static void downloadFile(String fileUrl, String savePath) {
        try {
            System.out.println("Скачивание в: " + savePath);

            URL website = new URL(fileUrl);
            ReadableByteChannel byteChannel = Channels.newChannel(website.openStream());
            FileOutputStream fileOutput = new FileOutputStream(savePath);
            fileOutput.getChannel().transferFrom(byteChannel, 0, Long.MAX_VALUE);
            fileOutput.close();
            byteChannel.close();
            System.out.println("Загружено: " + savePath);

        } catch (Exception e) {
            System.out.println("Ошибка загрузки: " + savePath + " - " + e.getMessage());
        }
    }
}