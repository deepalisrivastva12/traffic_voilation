package service;

import db.DBConnection;
import model.TrafficRule;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class TrafficRuleService {

    public static List<TrafficRule> getAllRules() {
        List<TrafficRule> rules = new ArrayList<>();
        String query = "SELECT rule_id, rule_name, fine_amount FROM traffic_rule";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(query)) {

            while (rs.next()) {
                rules.add(new TrafficRule(
                        rs.getInt("rule_id"),
                        rs.getString("rule_name"),
                        rs.getInt("fine_amount")
                ));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
        return rules;
    }
}
