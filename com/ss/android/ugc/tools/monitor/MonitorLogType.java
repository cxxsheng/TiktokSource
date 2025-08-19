package com.ss.android.ugc.tools.monitor;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class MonitorLogType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MonitorLogType[] $VALUES;
    public final String logType;

    static {
        MonitorLogType[] monitorLogTypeArr = new MonitorLogType[0];
        $VALUES = monitorLogTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(monitorLogTypeArr);
    }

    public static EnumEntries<MonitorLogType> getEntries() {
        return $ENTRIES;
    }

    public final String getLogType() {
        return this.logType;
    }

    public static MonitorLogType[] values() {
        return (MonitorLogType[]) $VALUES.clone();
    }

    public static MonitorLogType valueOf(String str) {
        return (MonitorLogType) Enum.valueOf(MonitorLogType.class, str);
    }
}
