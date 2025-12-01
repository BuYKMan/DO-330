package TQL5_log;

import java.util.ArrayList;
import java.util.List;

public class ToolDevelopmentData {
    private List<String> standards;
    private List<String> requirements;
    private String designStatus;
    private String implementationStatus;

    public ToolDevelopmentData() {
        this.standards = new ArrayList<>();
        this.requirements = new ArrayList<>();
    }

    public void addStandard(String standard) {
        standards.add(standard);
    }

    public void addRequirement(String requirement) {
        requirements.add(requirement);
    }

    public void setDesignStatus(String status) {
        this.designStatus = status;
    }

    public void setImplementationStatus(String status) {
        this.implementationStatus = status;
    }

    public List<String> getRequirements() {
        return requirements;
    }

    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("Development Standards:\n");
        for (String std : standards) {
            sb.append("  - ").append(std).append("\n");
        }
        sb.append("Requirements Count: ").append(requirements.size()).append("\n");
        sb.append("Design Status: ").append(designStatus).append("\n");
        sb.append("Implementation Status: ").append(implementationStatus).append("\n");
        return sb.toString();
    }
}
