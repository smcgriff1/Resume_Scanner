package com.resumescanner;

import com.fasterxml.jackson.annotation.JsonPropertyDescription;

import java.util.List;

public class AnalysisResult {

    @JsonPropertyDescription("Full name of the candidate as found in the resume")
    private String candidateName;

    @JsonPropertyDescription("Overall match score from 0 to 100, where 100 is a perfect match")
    private int overallScore;

    @JsonPropertyDescription("Brief explanation of why the candidate received this score")
    private String scoreExplanation;

    @JsonPropertyDescription("Keywords and skills from the job description that appear in the resume")
    private List<String> matchedKeywords;

    @JsonPropertyDescription("Important keywords and skills from the job description that are absent from the resume")
    private List<String> missingKeywords;

    @JsonPropertyDescription("Key strengths of the candidate relevant to this position")
    private List<String> strengths;

    @JsonPropertyDescription("Areas where the candidate does not meet the job requirements")
    private List<String> gaps;

    @JsonPropertyDescription("Brief overall summary of the candidate's fit for the role")
    private String summary;

    @JsonPropertyDescription("Overall recommendation: exactly one of 'Strong Match', 'Possible Match', or 'Weak Match'")
    private String recommendation;

    public AnalysisResult() {}

    public String getCandidateName() { return candidateName; }
    public void setCandidateName(String candidateName) { this.candidateName = candidateName; }

    public int getOverallScore() { return overallScore; }
    public void setOverallScore(int overallScore) { this.overallScore = overallScore; }

    public String getScoreExplanation() { return scoreExplanation; }
    public void setScoreExplanation(String scoreExplanation) { this.scoreExplanation = scoreExplanation; }

    public List<String> getMatchedKeywords() { return matchedKeywords; }
    public void setMatchedKeywords(List<String> matchedKeywords) { this.matchedKeywords = matchedKeywords; }

    public List<String> getMissingKeywords() { return missingKeywords; }
    public void setMissingKeywords(List<String> missingKeywords) { this.missingKeywords = missingKeywords; }

    public List<String> getStrengths() { return strengths; }
    public void setStrengths(List<String> strengths) { this.strengths = strengths; }

    public List<String> getGaps() { return gaps; }
    public void setGaps(List<String> gaps) { this.gaps = gaps; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    public String getRecommendation() { return recommendation; }
    public void setRecommendation(String recommendation) { this.recommendation = recommendation; }
}
