import java.io.*;
import java.net.URL;
import java.nio.channels.Channels;
import java.nio.channels.ReadableByteChannel;
import java.io.BufferedReader;
import java.io.FileReader;

public class Main {

    private static final String IN_FILE_TXT = "inFile.txt";

    public static void main(String[] args) {
        try (BufferedReader reader = new BufferedReader(new FileReader(IN_FILE_TXT))) {
            String imageUrl;
            int count = 1;

            while ((imageUrl = reader.readLine()) != null) {
                String fileName = "image_" + count + getFileExtension(imageUrl);
                System.out.println("Скачиваю: " + imageUrl);
                downloadUsingNIO(imageUrl, fileName);
                System.out.println("Файл сохранён: " + fileName);
                openInPaint(fileName);
                count++;
            }
        } catch (IOException e) {
            System.err.println("Ошибка: " + e.getMessage());
        }
    }
    private static void downloadUsingNIO(String strUrl, String file) throws IOException {
        URL url = new URL(strUrl);
        try (ReadableByteChannel byteChannel = Channels.newChannel(url.openStream());
             FileOutputStream stream = new FileOutputStream(file)) {
            stream.getChannel().transferFrom(byteChannel, 0, Long.MAX_VALUE);
        }
    }
    private static String getFileExtension(String url) {
        int lastDot = url.lastIndexOf('.');
        if (lastDot != -1) {
            return url.substring(lastDot);
        }
        return ".jpg";
    }
    private static void openInPaint(String filePath) {
        try {
            String paintPath = "mspaint.exe";
            new ProcessBuilder(paintPath, filePath).start();
            System.out.println("Открыта картинка в Paint: " + filePath);
        } catch (IOException e) {
            System.err.println("Ошибка при запуске Paint: " + e.getMessage());
        }
    }
}
