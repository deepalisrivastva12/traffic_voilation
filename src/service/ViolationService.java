package service;

import db.DBConnection;
import java.sql.*;

public class ViolationService {

    public static int recordViolation(String vehicleNo, String ownerName, int ownerAge, int ruleId) {
        String selectQuery = "SELECT fine_amount, rule_name, notes FROM traffic_rule WHERE rule_id=?";
        String insertQuery = "INSERT INTO violation(vehicle_no, owner_name, owner_age, rule_id, fine_amount, notes, violation_time) VALUES (?,?,?,?,?,?,NOW())";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps1 = con.prepareStatement(selectQuery)) {

            ps1.setInt(1, ruleId);

            try (ResultSet rs = ps1.executeQuery()) {
                if (!rs.next()) {
                    System.out.println("❌ Invalid rule selected!");
                    return 0;
                }

                int fine = rs.getInt("fine_amount");
                String ruleName = rs.getString("rule_name");
                String notes = rs.getString("notes");

                // Insert violation record including notes
                try (PreparedStatement ps2 = con.prepareStatement(insertQuery)) {
                    ps2.setString(1, vehicleNo);
                    ps2.setString(2, ownerName);
                    ps2.setInt(3, ownerAge);
                    ps2.setInt(4, ruleId);
                    ps2.setInt(5, fine);
                    ps2.setString(6, notes);
                    ps2.executeUpdate();
                }

                // Print challan
                System.out.println("\n🚨 Challan Generated!");
                System.out.println("Owner: " + ownerName + ", Age: " + ownerAge);
                System.out.println("Vehicle No: " + vehicleNo);
                System.out.println("Violation: " + ruleName);
                System.out.println("Fine Amount: ₹" + fine);
                if (notes != null && !notes.isEmpty()) {
                    System.out.println("Note: " + notes);
                }
                System.out.println("Time: " + java.time.LocalDateTime.now());
                System.out.println("====================================");

                return fine;
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }
}
