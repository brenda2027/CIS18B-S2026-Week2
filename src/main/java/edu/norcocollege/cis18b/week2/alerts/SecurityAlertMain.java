package edu.norcocollege.cis18b.week2.alerts;

public class SecurityAlertMain {

    public static void main(String [] args) {
            var manager = new SecurityAlertManager();
    
            var a1 = new SecurityAlert("AL-101", "login-service", "LOW",
                    "Multiple failed logins from the same IP.", System.currentTimeMillis() - 12_000);
            var a2 = new SecurityAlert("AL-202", "api-gateway", "HIGH",
                    "Traffic spike suggests possible abuse.", System.currentTimeMillis() - 8_000);
            var a3 = new SecurityAlert("AL-303", "db-cluster", "CRITICAL",
                    "Suspicious export activity detected.", System.currentTimeMillis() - 3_000);
    
            manager.addAlert(a1);
            manager.addAlert(a2);
            manager.addAlert(a3);
            
            var highAlerts = manager.findBySeverity("HIGH");
            var lookup = manager.findById("AL-303");
    
            int total = manager.findBySeverity("LOW").size()
                    + manager.findBySeverity("MEDIUM").size()
                    + manager.findBySeverity("HIGH").size()
                    + manager.findBySeverity("CRITICAL").size();
    
            int highCount = (int) manager.findBySeverity("HIGH").stream().count()
                    + (int) manager.findBySeverity("CRITICAL").stream().count();
    
            System.out.println("""
                    ==== SECURITY ALERT REPORT ===
                    Total Alerts: %d
                    High Severity Alerts: %d
                    """.formatted(total, highCount));

            System.out.println("HIGH Alerts:");
            highAlerts.forEach(a-> System.out.println(" - " + a.id() + ": " + a.description()));

            System.out.println("\nLookup by ID (AL-303):");
            lookup.ifPresentOrElse(
                a -> {
                    System.out.println(a);
                    System.out.println("Recommendation: "+ manager.getSeverityRecommendation(a));
                },
                () -> System.out.println("Not found")
            );
    }
}