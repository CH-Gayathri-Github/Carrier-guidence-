import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

/**
 * CareerDAO.java
 * Data Access Object for the careers table.
 * Uses indexed lookups (idx_careers_field) for optimized filtering by field.
 */
public class CareerDAO {

    public int addCareer(Career career) {
        String sql = "INSERT INTO careers (title, field, required_skills, education_required, avg_salary, growth_prospect) VALUES (?, ?, ?, ?, ?, ?)";
        int generatedId = -1;

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {

            ps.setString(1, career.getTitle());
            ps.setString(2, career.getField());
            ps.setString(3, career.getRequiredSkills());
            ps.setString(4, career.getEducationRequired());
            ps.setDouble(5, career.getAvgSalary());
            ps.setString(6, career.getGrowthProspect());

            int rows = ps.executeUpdate();
            if (rows > 0) {
                ResultSet keys = ps.getGeneratedKeys();
                if (keys.next()) {
                    generatedId = keys.getInt(1);
                }
            }
        } catch (SQLException e) {
            System.out.println("Error adding career: " + e.getMessage());
        }
        return generatedId;
    }

    public List<Career> getAllCareers() {
        List<Career> careers = new ArrayList<>();
        String sql = "SELECT * FROM careers ORDER BY career_id";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {

            while (rs.next()) {
                careers.add(mapRowToCareer(rs));
            }
        } catch (SQLException e) {
            System.out.println("Error fetching careers: " + e.getMessage());
        }
        return careers;
    }

    /** Uses idx_careers_field for fast lookups when filtering by field. */
    public List<Career> getCareersByField(String field) {
        List<Career> careers = new ArrayList<>();
        String sql = "SELECT * FROM careers WHERE field = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, field);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    careers.add(mapRowToCareer(rs));
                }
            }
        } catch (SQLException e) {
            System.out.println("Error fetching careers by field: " + e.getMessage());
        }
        return careers;
    }

    public boolean updateCareer(Career career) {
        String sql = "UPDATE careers SET title = ?, field = ?, required_skills = ?, education_required = ?, avg_salary = ?, growth_prospect = ? WHERE career_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, career.getTitle());
            ps.setString(2, career.getField());
            ps.setString(3, career.getRequiredSkills());
            ps.setString(4, career.getEducationRequired());
            ps.setDouble(5, career.getAvgSalary());
            ps.setString(6, career.getGrowthProspect());
            ps.setInt(7, career.getCareerId());

            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error updating career: " + e.getMessage());
            return false;
        }
    }

    public boolean deleteCareer(int careerId) {
        String sql = "DELETE FROM careers WHERE career_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, careerId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error deleting career: " + e.getMessage());
            return false;
        }
    }

    private Career mapRowToCareer(ResultSet rs) throws SQLException {
        Career c = new Career();
        c.setCareerId(rs.getInt("career_id"));
        c.setTitle(rs.getString("title"));
        c.setField(rs.getString("field"));
        c.setRequiredSkills(rs.getString("required_skills"));
        c.setEducationRequired(rs.getString("education_required"));
        c.setAvgSalary(rs.getDouble("avg_salary"));
        c.setGrowthProspect(rs.getString("growth_prospect"));
        return c;
    }
}
