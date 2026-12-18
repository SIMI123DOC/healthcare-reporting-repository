package reports;

/** Represents an aggregated monthly hospital discharge summary. */
public class DischargeSummary {
    private final String month;
    private final int totalAdmissions;
    private final int totalDischarges;

    public DischargeSummary(String month, int totalAdmissions, int totalDischarges) {
        if (month == null || month.isBlank()) throw new IllegalArgumentException("Month is required");
        if (totalAdmissions < 0 || totalDischarges < 0) throw new IllegalArgumentException("Counts cannot be negative");
        this.month = month;
        this.totalAdmissions = totalAdmissions;
        this.totalDischarges = totalDischarges;
    }

    public String getMonth() { return month; }
    public int getTotalAdmissions() { return totalAdmissions; }
    public int getTotalDischarges() { return totalDischarges; }

    public String toReportLine() {
        return month + ": admissions=" + totalAdmissions + ", discharges=" + totalDischarges;
    }
}
