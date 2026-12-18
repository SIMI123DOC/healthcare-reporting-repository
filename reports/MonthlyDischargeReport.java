package reports;

import java.util.List;
import java.util.stream.Collectors;

/** Builds a printable monthly discharge summary from aggregated records. */
public class MonthlyDischargeReport {
    public String generate(List<DischargeSummary> summaries) {
        if (summaries == null || summaries.isEmpty()) return "No discharge data available.";
        // Keep report rows in the supplied month order.
        return summaries.stream()
                .map(DischargeSummary::toReportLine)
                .collect(Collectors.joining(System.lineSeparator()));
    }
}
