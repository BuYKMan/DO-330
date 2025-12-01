package TQL5_log;

import java.util.ArrayList;
import java.util.List;

public class QualityAssurance {
    private List<String> audits;

    public QualityAssurance() {
        this.audits = new ArrayList<>();
    }

    public void addAudit(String audit) {
        audits.add(audit);
    }

    public String generateReport() {
        StringBuilder sb = new StringBuilder();
        sb.append("Quality Assurance Audits:\n");
        for (String audit : audits) {
            sb.append("  - ").append(audit).append("\n");
        }
        return sb.toString();
    }
}
