package TQL5_log;

import java.util.ArrayList;
import java.util.List;

class ToolPlanningData {
    private String toolName;
    private String toolVersion;
    private String developmentAssurance;
    private List<String> requiredDocuments;

    public ToolPlanningData(String toolName, String toolVersion, String developmentAssurance) {
        this.toolName = toolName;
        this.toolVersion = toolVersion;
        this.developmentAssurance = developmentAssurance;
        this.requiredDocuments = new ArrayList<>();
    }

    public void addRequiredDocument(String doc) {
        requiredDocuments.add(doc);
    }

    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("Tool Name: ").append(toolName).append("\n");
        sb.append("Version: ").append(toolVersion).append("\n");
        sb.append("Development Assurance: ").append(developmentAssurance).append("\n");
        sb.append("Required Documents:\n");
        for (String doc : requiredDocuments) {
            sb.append("  - ").append(doc).append("\n");
        }
        return sb.toString();
    }

    public String getToolName() { return toolName; }
    public String getToolVersion() { return toolVersion; }
    public String getDevelopmentAssurance() { return developmentAssurance; }
}
