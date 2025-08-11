package app;

import java.sql.*;

public class EmploymentDAO {
    public static void insertApplication(ApplicantData a, EmploymentData e, ApplicationMeta m) throws SQLException {
        String applicantSql = "INSERT INTO Applicant(full_name, address, phone, email, gender, highest_education) VALUES(?,?,?,?,?,?)";
        String employmentSql = "INSERT INTO Employment(desired_position, available_date, desired_salary) VALUES(?,?,?)";
        String applicationSql = "INSERT INTO EmploymentApplication(applicant_id, employment_id, legally_authorized, relatives_in_company, further_explanation) VALUES(?,?,?,?,?)";

        try (Connection conn = DBUtil.getConnection()) {
            conn.setAutoCommit(false);
            try (PreparedStatement psA = conn.prepareStatement(applicantSql, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement psE = conn.prepareStatement(employmentSql, Statement.RETURN_GENERATED_KEYS);
                 PreparedStatement psApp = conn.prepareStatement(applicationSql)) {

                psA.setString(1, a.fullName);
                psA.setString(2, a.address);
                psA.setString(3, a.phone);
                psA.setString(4, a.email);
                psA.setString(5, a.gender);
                psA.setString(6, a.education);
                psA.executeUpdate();
                int applicantId = getGeneratedId(psA);

                psE.setString(1, e.desiredPosition);
                psE.setDate(2, Date.valueOf(e.availableDate));
                psE.setBigDecimal(3, e.desiredSalary);
                psE.executeUpdate();
                int employmentId = getGeneratedId(psE);

                psApp.setInt(1, applicantId);
                psApp.setInt(2, employmentId);
                psApp.setBoolean(3, m.legallyAuthorized);
                psApp.setBoolean(4, m.relativesInCompany);
                psApp.setString(5, m.explanation == null ? "" : m.explanation.trim());
                psApp.executeUpdate();

                conn.commit();
            } catch (Exception ex) {
                conn.rollback();
                throw ex;
            } finally {
                conn.setAutoCommit(true);
            }
        }
    }

    private static int getGeneratedId(PreparedStatement ps) throws SQLException {
        try (ResultSet rs = ps.getGeneratedKeys()) {
            if (rs.next()) return rs.getInt(1);
            throw new SQLException("No generated key returned.");
        }
    }

    public static class ApplicantData {
        public String fullName, address, phone, email, gender, education;
    }
    public static class EmploymentData {
        public String desiredPosition;
        public java.time.LocalDate availableDate;
        public java.math.BigDecimal desiredSalary;
    }
    public static class ApplicationMeta {
        public boolean legallyAuthorized, relativesInCompany;
        public String explanation;
    }
}
