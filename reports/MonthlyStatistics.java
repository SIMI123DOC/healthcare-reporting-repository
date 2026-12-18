package reports;

/** Calculates simple monthly discharge statistics. */
public final class MonthlyStatistics {
    private MonthlyStatistics() { }

    public static double dischargeRate(int admissions, int discharges) {
        if (admissions <= 0) return 0.0;
        return (discharges * 100.0) / admissions;
    }

    public static int netPatientChange(int admissions, int discharges) {
        return admissions - discharges;
    }
}

// Reporting calculations are kept independent of presentation formatting.
