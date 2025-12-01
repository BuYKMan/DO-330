package TQL5_log;

import java.util.ArrayList;
import java.util.List;

public class ConfigurationManagement {
    private List<String> activities;

    public ConfigurationManagement() {
        this.activities = new ArrayList<>();
    }

    public void addActivity(String activity) {
        activities.add(activity);
    }

    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("Configuration Management Activities:\n");
        for (String activity : activities) {
            sb.append("  - ").append(activity).append("\n");
        }
        return sb.toString();
    }
}
