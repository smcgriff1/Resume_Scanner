package com.resumescanner;

import com.anthropic.client.AnthropicClient;
import com.anthropic.client.okhttp.AnthropicOkHttpClient;
import com.anthropic.models.messages.Message;
import com.anthropic.models.messages.MessageCreateParams;
import com.anthropic.models.messages.Model;
import com.anthropic.models.messages.StructuredMessageCreateParams;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.util.List;

public class ClaudeAnalyzer {

    private final AnthropicClient client;
    private final ObjectMapper objectMapper;

    public ClaudeAnalyzer() {
        this.client = AnthropicOkHttpClient.fromEnv();
        this.objectMapper = new ObjectMapper();
    }

    public AnalysisResult analyze(String resumeText, String jobDescription,
                                  List<String> preMatchedKeywords, List<String> preMissingKeywords) {
        String prompt = buildPrompt(resumeText, jobDescription, preMatchedKeywords, preMissingKeywords);

        StructuredMessageCreateParams<AnalysisResult> params = MessageCreateParams.builder()
                .model(Model.CLAUDE_OPUS_4_6)
                .maxTokens(4096L)
                .system("""
                        You are an expert recruiter and resume analyst with deep knowledge across many industries.
                        Evaluate resumes fairly, focusing on relevant skills, experience quality, and overall fit.
                        Always respond with complete, well-reasoned analysis.
                        """)
                .outputConfig(AnalysisResult.class)
                .addUserMessage(prompt)
                .build();

        return client.messages().create(params).content().stream()
                .flatMap(block -> block.text().stream())
                .map(typedBlock -> typedBlock.text())
                .findFirst()
                .orElseThrow(() -> new RuntimeException("No analysis result returned from Claude"));
    }

    private String buildPrompt(String resumeText, String jobDescription,
                                List<String> matched, List<String> missing) {
        return """
                Analyze the following resume against the job description and provide a thorough assessment.

                A keyword pre-analysis has been performed:
                - Keywords found in resume (%d): %s
                - Keywords missing from resume (%d): %s

                Use these keyword results as a starting point, but go beyond simple keyword matching.
                Consider the depth of experience, context of skills, career progression, and overall
                suitability for the role. Validate or refine the keyword lists based on your reading
                of the full documents.

                ---
                JOB DESCRIPTION:
                %s

                ---
                RESUME:
                %s
                """.formatted(
                matched.size(), matched.isEmpty() ? "none" : String.join(", ", matched),
                missing.size(), missing.isEmpty() ? "none" : String.join(", ", missing),
                jobDescription,
                resumeText
        );
    }
}
