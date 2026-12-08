import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.AbstractMap;

/**
 * RecommendationEngine.java
 * Core "Smart" logic of the system.
 * Matches a student's chosen skills/interests against the careers table
 * and ranks results by overlap score (basic recommendation algorithm).
 */
public class RecommendationEngine {

    private final CareerDAO careerDAO;

    public RecommendationEngine() {
        this.careerDAO = new CareerDAO();
    }

    /**
     * Computes a match score for every career and returns the top N matches,
     * highest score first. A score of 0 means no skill overlap.
     */
    public List<Map.Entry<Career, Integer>> recommend(List<String> studentSkills, int topN) {
        List<Career> allCareers = careerDAO.getAllCareers();
        List<Map.Entry<Career, Integer>> scored = new ArrayList<>();

        for (Career career : allCareers) {
            int score = computeMatchScore(career.getRequiredSkills(), studentSkills);
            scored.add(new AbstractMap.SimpleEntry<>(career, score));
        }

        scored.sort(Comparator.comparingInt((Map.Entry<Career, Integer> e) -> e.getValue()).reversed());

        if (scored.size() > topN) {
            return scored.subList(0, topN);
        }
        return scored;
    }

    /** Counts how many of the student's skills appear in the career's required skill list. */
    private int computeMatchScore(String requiredSkillsCsv, List<String> studentSkills) {
        String[] requiredSkills = requiredSkillsCsv.split(",");
        int score = 0;

        for (String required : requiredSkills) {
            String requiredClean = required.trim().toLowerCase();
            for (String studentSkill : studentSkills) {
                if (requiredClean.equals(studentSkill.trim().toLowerCase())) {
                    score++;
                    break;
                }
            }
        }
        return score;
    }

    /** Persists a recommendation result into the career_recommendations log table. */
    public void logRecommendation(int studentId, int careerId, int matchScore) {
        String sql = "INSERT INTO career_recommendations (student_id, career_id, match_score) VALUES (?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, studentId);
            ps.setInt(2, careerId);
            ps.setInt(3, matchScore);
            ps.executeUpdate();
        } catch (SQLException e) {
            System.out.println("Error logging recommendation: " + e.getMessage());
        }
    }
}
