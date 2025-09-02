package com.quiz.util;

import java.io.*;
import java.nio.charset.StandardCharsets;
import java.nio.file.*;
import java.util.*;

public class FileUtil {
    public static void ensureDir(String path) {
        try {
            Files.createDirectories(Paths.get(path));
        } catch (IOException e) {
            throw new RuntimeException("Cannot create directory: " + path, e);
        }
    }

    public static void writeStringToFile(String path, String content) throws IOException {
        Files.write(Paths.get(path), content.getBytes(StandardCharsets.UTF_8));
    }

    public static String readStringFromFile(String path) throws IOException {
        byte[] bytes = Files.readAllBytes(Paths.get(path));
        return new String(bytes, StandardCharsets.UTF_8);
    }

    public static List<String> listFiles(String dir, String extension) {
        File folder = new File(dir);
        File[] files = folder.listFiles((d, name) -> name.toLowerCase().endsWith(extension.toLowerCase()));
        List<String> result = new ArrayList<>();
        if (files != null) {
            for (File f : files) result.add(f.getAbsolutePath());
        }
        Collections.sort(result);
        return result;
    }
}
