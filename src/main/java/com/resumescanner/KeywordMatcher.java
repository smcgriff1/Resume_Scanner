package com.resumescanner;

import java.util.*;
import java.util.stream.Collectors;

public class KeywordMatcher {

    private static final Set<String> STOP_WORDS = Set.of(
        "the", "and", "for", "are", "but", "not", "you", "all", "can", "her", "was", "one",
        "our", "out", "day", "get", "has", "him", "his", "how", "its", "may", "new", "now",
        "old", "see", "two", "way", "who", "boy", "did", "man", "end", "put", "too", "any",
        "with", "have", "this", "will", "your", "from", "they", "know", "want", "been",
        "good", "much", "some", "time", "very", "when", "come", "here", "just", "like",
        "long", "make", "many", "over", "such", "take", "than", "them", "then", "well",
        "were", "what", "also", "back", "call", "each", "even", "give", "high", "keep",
        "last", "left", "life", "next", "open", "same", "turn", "work", "year", "able",
        "that", "into", "more", "most", "must", "need", "only", "role", "both", "done",
        "help", "look", "move", "play", "show", "tell", "use", "used", "using", "about",
        "above", "after", "again", "along", "apply", "being", "below", "between", "bring",
        "build", "carry", "click", "close", "could", "cross", "daily", "doing", "drive",
        "early", "equal", "every", "found", "given", "going", "group", "heavy", "house",
        "large", "learn", "light", "might", "money", "month", "never", "often", "other",
        "place", "point", "power", "press", "prior", "reach", "ready", "right", "river",
        "shall", "short", "since", "small", "sound", "spell", "stand", "start", "still",
        "stood", "study", "their", "there", "these", "think", "those", "three", "under",
        "until", "watch", "where", "which", "while", "white", "whole", "whose", "within",
        "without", "world", "would", "write", "years", "across", "always", "amount",
        "before", "beside", "beyond", "change", "create", "during", "effort", "enough",
        "follow", "future", "happen", "having", "though", "toward", "unless", "should",
        "please", "strong", "ensure", "skills", "experience", "required", "preferred",
        "responsibilities", "qualifications", "including", "position", "candidate"
    );

    /**
     * Returns keywords from the job description that also appear in the resume.
     */
    public List<String> getMatchedKeywords(String jobDescription, String resumeText) {
        Set<String> jobKeywords = extractKeywords(jobDescription);
        String resumeLower = resumeText.toLowerCase();
        return jobKeywords.stream()
                .filter(kw -> resumeLower.contains(kw.toLowerCase()))
                .sorted()
                .collect(Collectors.toList());
    }

    /**
     * Returns keywords from the job description that do NOT appear in the resume.
     */
    public List<String> getMissingKeywords(String jobDescription, String resumeText) {
        Set<String> jobKeywords = extractKeywords(jobDescription);
        String resumeLower = resumeText.toLowerCase();
        return jobKeywords.stream()
                .filter(kw -> !resumeLower.contains(kw.toLowerCase()))
                .sorted()
                .collect(Collectors.toList());
    }

    private Set<String> extractKeywords(String text) {
        // Tokenize on whitespace and common punctuation
        String[] tokens = text.split("[\\s,;:.()\\[\\]{}\"'/\\\\|!?@#$%^&*+=<>~`]+");
        Set<String> keywords = new LinkedHashSet<>();

        for (String token : tokens) {
            // Strip trailing hyphens or dashes
            String cleaned = token.replaceAll("^[-–—]+|[-–—]+$", "").trim();
            if (cleaned.length() <= 2) continue;
            if (STOP_WORDS.contains(cleaned.toLowerCase())) continue;

            // Keep tokens that look like skills or tech terms:
            // - Contains uppercase letters (e.g., "Java", "AWS", "CI/CD" already split)
            // - Longer substantive words
            // - Years/versions (e.g., "Python3", "Java11")
            if (cleaned.length() >= 3) {
                keywords.add(cleaned);
            }
        }

        // Also extract common multi-word tech phrases
        String lower = text.toLowerCase();
        List<String> phrases = List.of(
            "machine learning", "deep learning", "natural language processing",
            "computer vision", "data science", "data engineering", "software engineering",
            "continuous integration", "continuous deployment", "test driven development",
            "object oriented", "micro services", "microservices", "rest api",
            "agile methodology", "scrum master", "project management",
            "version control", "cloud computing", "distributed systems"
        );
        for (String phrase : phrases) {
            if (lower.contains(phrase)) {
                keywords.add(phrase);
            }
        }

        return keywords;
    }
}
