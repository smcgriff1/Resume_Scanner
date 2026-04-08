package com.resumescanner;

import org.apache.pdfbox.Loader;
import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.text.PDFTextStripper;

import java.io.File;
import java.io.IOException;

public class ResumeParser {

    public String parse(String pdfPath) throws IOException {
        File file = new File(pdfPath);
        if (!file.exists()) {
            throw new IllegalArgumentException("Resume file not found: " + pdfPath);
        }
        if (!pdfPath.toLowerCase().endsWith(".pdf")) {
            throw new IllegalArgumentException("Resume must be a PDF file: " + pdfPath);
        }

        try (PDDocument document = Loader.loadPDF(file)) {
            PDFTextStripper stripper = new PDFTextStripper();
            String text = stripper.getText(document);
            if (text == null || text.isBlank()) {
                throw new IllegalStateException("No text could be extracted from the PDF. It may be image-based.");
            }
            return text.trim();
        }
    }
}
