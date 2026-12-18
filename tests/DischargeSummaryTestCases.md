# Discharge summary validation cases

| Case | Input | Expected result |
|---|---|---|
| Valid monthly data | April, 120 admissions, 110 discharges | Report contains both counts |
| Zero admissions | 0 admissions, 0 discharges | Discharge rate is 0.0 |
| Negative count | -1 admissions | Constructor rejects the input |
| Discharge rate | 100 admissions, 80 discharges | 80.0 percent |
| Net patient change | 120 admissions, 110 discharges | 10 |

These are test-design cases for the sample; they are not a claim that an automated test suite has been run.

| Report generation | Two monthly summaries | Output contains one line per month in input order |
| Empty report | Empty list | `No discharge data available.` |
