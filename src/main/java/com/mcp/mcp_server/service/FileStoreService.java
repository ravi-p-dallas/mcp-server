package com.mcp.mcp_server.service;

import org.springframework.ai.tool.annotation.Tool;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.nio.file.*;

@Service
public class FileStoreService {

    private final Path basePath = Paths.get("path/to/your/local/filestore");

    @org.springframework.ai.tool.annotation.Tool
    public String searchFiles(String query) throws IOException {
        StringBuilder results = new StringBuilder();
        Files.walk(basePath)
                .filter(Files::isRegularFile)
                .filter(p -> p.getFileName().toString().contains(query))
                .forEach(p -> results.append(p).append("\n"));
        return "Found files: " + results.toString();
    }

    @Tool
    public String readFileContent(String fileName) throws IOException {
        Path filePath = basePath.resolve(fileName);
        if (Files.exists(filePath) && Files.isReadable(filePath)) {
            return Files.readString(filePath);
        }
        return "Error: File not found or not readable.";
    }
}
