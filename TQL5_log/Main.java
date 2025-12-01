package TQL5_log;

import java.util.*;

/**
 * DO-330 TQL-5 Tool Qualification Framework
 * Tool Qualification Level 5: En yüksek güvenilirlik seviyesi
 *
 * Bu kod DO-330 standardının tüm aşamalarını içerir:
 * 1. Tool Planning
 * 2. Tool Development
 * 3. Tool Verification
 * 4. Tool Configuration Management
 * 5. Tool Quality Assurance
 */



// TQL5_log.Main Demo Class
public class Main {
    public static void main(String[] args) {
        System.out.println("DO-330 Tool Qualification Process - TQL-5");
        System.out.println("Başlatılıyor...\n");

        ToolQualificationManager manager = new ToolQualificationManager();

        // DO-330 akış şemasını takip et

        // 1. Tool Planning
        manager.initializeToolPlanning(
                "Safety Critical Analyzer Tool",
                "1.0.0",
                "DAL-A"
        );

        // 2. Tool Development Planning
        manager.performToolDevelopmentPlanning();

        // 3. Tool Requirements Definition
        List<String> requirements = Arrays.asList(
                "REQ-001: Tool shall analyze source code for DO-178C compliance",
                "REQ-002: Tool shall generate traceability reports",
                "REQ-003: Tool shall verify structural coverage metrics",
                "REQ-004: Tool shall detect coding standard violations",
                "REQ-005: Tool shall support MC/DC coverage analysis"
        );
        manager.defineToolRequirements(requirements);

        // 4. Tool Design
        manager.performToolDesign();

        // 5. Tool Implementation
        manager.implementTool();

        // 6. Tool Verification
        manager.performToolVerification();

        // 7. Configuration Management
        manager.setupConfigurationManagement();

        // 8. Quality Assurance
        manager.performQualityAssurance();

        // 9. Tool Qualification Data Package
        manager.generateQualificationDataPackage();

        // 10. Tool Accomplishment Summary
        manager.generateToolAccomplishmentSummary();

        // Audit log'u göster
        manager.printAuditLog();

        System.out.println("\nDO-330 TQL-5 qualification process tamamlandı!");
    }
}