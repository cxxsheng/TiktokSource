package com.ss.bytertc.engine.data;

/* loaded from: classes8.dex */
public enum AggregationOption {
    MIN(0),
    MAX(1),
    MAJORITY(2);

    public int value;

    public int value() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        if (this == MIN) {
            return "AggregationOptionMin";
        }
        if (this == MAX) {
            return "AggregationOptionMax";
        }
        if (this != MAJORITY) {
            return "AggregationOptionMin";
        }
        return "AggregationOptionMajority";
    }

    AggregationOption(int i) {
        this.value = i;
    }
}
