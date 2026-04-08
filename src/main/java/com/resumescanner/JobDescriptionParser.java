package com.resumescanner;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

public class JobDescriptionParser {

    public String parse(String filePath) throws IOException {
        File file = new File(filePath);
        if (!file.exists()) {
            throw new IllegalArgumentException("Job description file not found: " + filePath);
        }

        String content = Files.readString(file.toPath()).trim();
        if (content.isBlank()) {
            throw new IllegalStateException("Job description file is empty: " + filePath);
        }
        return content;
    }
}
