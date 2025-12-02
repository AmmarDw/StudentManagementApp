package org.example;

/**
 * GradesEnum represents the allowed letter grades in the system.
 * Each constant has a label (e.g. "A+") and a description (range or meaning).
 */
public enum GradesEnum {

    A_PLUS("A+", "95 - 100"),
    A("A", "90 - 94"),
    B_PLUS("B+", "85 - 89"),
    B("B", "80 - 84"),
    C_PLUS("C+", "75 - 79"),
    C("C", "70 - 74"),
    D_PLUS("D+", "65 - 69"),
    D("D", "60 - 64"),
    F("F", "0 - 59"),
    W("W", "Withdraw");

    private final String label;
    private final String description;

    GradesEnum(String label, String description) {
        this.label = label;
        this.description = description;
    }

    /**
     * @return short grade label (e.g. "A+").
     */
    public String getLabel() {
        return label;
    }

    /**
     * @return human-readable description (e.g. "95 - 100").
     */
    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        // Default printed value is the short label.
        return label;
    }
}