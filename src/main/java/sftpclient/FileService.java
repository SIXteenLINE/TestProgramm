package sftpclient;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.*;

public class FileService {
    public static TreeMap<String, String> loadFile(String fileName) {
        File file = new File(fileName);
        TreeMap<String, String> map = new TreeMap<String, String>();

        if (!file.exists()) {
            return map;
        }
        try {
            Scanner scanner = new Scanner(file);
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                String[] parts = line.split("=");
                if (parts.length == 2) {
                    map.put(parts[0], parts[1]);
                }
            }
            scanner.close();

        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        return map;
    }

    public static void saveFile(String fileName, Map<String, String> map) {
        File file = new File(fileName);
        try (PrintWriter writer = new PrintWriter(file)) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                writer.println(entry.getKey() + "=" + entry.getValue());
            }
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
