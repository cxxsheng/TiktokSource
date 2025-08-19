package com.bytedance.platform.aio;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Severity {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Severity[] $VALUES;
    public static final Severity DEBUG;
    public static final Severity ERROR;
    public static final Severity INFO;

    public static EnumEntries<Severity> getEntries() {
        return $ENTRIES;
    }

    public static Severity[] values() {
        return (Severity[]) $VALUES.clone();
    }

    static {
        Severity severity = new Severity("DEBUG", 0);
        DEBUG = severity;
        Severity severity2 = new Severity("INFO", 1);
        INFO = severity2;
        Severity severity3 = new Severity("ERROR", 2);
        ERROR = severity3;
        Severity[] severityArr = {severity, severity2, severity3};
        $VALUES = severityArr;
        $ENTRIES = EnumEntriesKt.enumEntries(severityArr);
    }

    public static Severity valueOf(String str) {
        return (Severity) Enum.valueOf(Severity.class, str);
    }

    public Severity(String str, int i) {
    }
}
