package com.resumescanner;

import java.util.List;

public class Main {

    public static void main(String[] args) {
        String resumePath = null;
        String jobPath = null;
        String outputPath = null;

        for (int i = 0; i < args.length - 1; i++) {
            switch (args[i]) {
                case "--resume" -> resumePath = args[++i];
                case "--job"    -> jobPath    = args[++i];
                case "--output" -> outputPath = args[++i];
            }
        }

        if (resumePath == null || jobPath == null || outputPath == null) {
            System.err.println("Usage: resume-scanner --resume <resume.pdf> --job <job.txt> --output <result.json>");
            System.err.println();
            System.err.println("  --resume   Path to the candidate's resume (PDF)");
            System.err.println("  --job      Path to the job description (text file)");
            System.err.println("  --output   Path for the JSON results file");
            System.err.println();
            System.err.println("Requires ANTHROPIC_API_KEY environment variable.");
            System.exit(1);
        }

        if (System.getenv("ANTHROPIC_API_KEY") == null || System.getenv("ANTHROPIC_API_KEY").isBlank()) {
            System.err.println("Error: ANTHROPIC_API_KEY environment variable is not set.");
            System.exit(1);
        }

        try {
            System.out.println("Parsing resume: " + resumePath);
            String resumeText = new ResumeParser().parse(resumePath);
            System.out.println("  Extracted " + resumeText.length() + " characters.");

            System.out.println("Reading job description: " + jobPath);
            String jobDescription = new JobDescriptionParser().parse(jobPath);
            System.out.println("  Read " + jobDescription.length() + " characters.");

            System.out.println("Running keyword analysis...");
            KeywordMatcher matcher = new KeywordMatcher();
            List<String> matched = matcher.getMatchedKeywords(jobDescription, resumeText);
            List<String> missing = matcher.getMissingKeywords(jobDescription, resumeText);
            System.out.println("  Matched keywords: " + matched.size());
            System.out.println("  Missing keywords: " + missing.size());

            System.out.println("Analyzing with Claude (claude-opus-4-6)...");
            AnalysisResult result = new ClaudeAnalyzer().analyze(resumeText, jobDescription, matched, missing);

            System.out.println("Writing results to: " + outputPath);
            new ResultWriter().write(result, outputPath);

            System.out.println();
            System.out.println("=== Analysis Complete ===");
            System.out.println("Candidate:      " + result.getCandidateName());
            System.out.printf( "Score:          %d/100%n", result.getOverallScore());
            System.out.println("Recommendation: " + result.getRecommendation());
            System.out.println("Summary:        " + result.getSummary());

        } catch (IllegalArgumentException e) {
            System.err.println("Input error: " + e.getMessage());
            System.exit(1);
        } catch (Exception e) {
            System.err.println("Error: " + e.getMessage());
            e.printStackTrace();
            System.exit(1);
        }
    }
}
