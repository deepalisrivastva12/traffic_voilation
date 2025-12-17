package model;

public class TrafficRule {
    private int ruleId;
    private String ruleName;
    private int fine;

    public TrafficRule(int ruleId, String ruleName, int fine) {
        this.ruleId = ruleId;
        this.ruleName = ruleName;
        this.fine = fine;
    }

    public int getRuleId() { return ruleId; }
    public String getRuleName() { return ruleName; }
    public int getFine() { return fine; }
}
