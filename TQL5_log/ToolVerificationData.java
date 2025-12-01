package TQL5_log;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class ToolVerificationData {
    private Map<String, String> testCases;
    private double statementCoverage;
    private double branchCoverage;
    private double mcdcCoverage;
    private List<String> robustnessTests;
    private String requirementsTestingStatus;

    public ToolVerificationData() {
        this.testCases = new HashMap<>();
        this.robustnessTests = new ArrayList<>();
    }

    public void addTestCase(String testId, String requirement) {
        testCases.put(testId, requirement);
    }

    public void setStatementCoverage(double coverage) {
        this.statementCoverage = coverage;
    }

    public void setBranchCoverage(double coverage) {
        this.branchCoverage = coverage;
    }

    public void setMCDCCoverage(double coverage) {
        this.mcdcCoverage = coverage;
    }

    public void addRobustnessTest(String test) {
        robustnessTests.add(test);
    }

    public void setRequirementsTestingStatus(String status) {
        this.requirementsTestingStatus = status;
    }

    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("Test Cases Count: ").append(testCases.size()).append("\n");
        sb.append("Requirements Testing: ").append(requirementsTestingStatus).append("\n");
        sb.append("Statement Coverage: ").append(statementCoverage).append("%\n");
        sb.append("Branch Coverage: ").append(branchCoverage).append("%\n");
        sb.append("MC/DC Coverage: ").append(mcdcCoverage).append("% (TQL-5 Required)\n");
        sb.append("Robustness Tests:\n");
        for (String test : robustnessTests) {
            sb.append("  - ").append(test).append("\n");
        }
        return sb.toString();
    }
}
