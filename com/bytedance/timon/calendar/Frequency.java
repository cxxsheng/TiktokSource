package com.bytedance.timon.calendar;

/* loaded from: classes30.dex */
public enum Frequency {
    DAILY("DAILY"),
    WEEKLY("WEEKLY"),
    MONTHLY("MONTHLY"),
    YEARLY("YEARLY");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    Frequency(String str) {
        this.value = str;
    }
}
