package com.bytedance.android.livesdk.revenue.log;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class LogCommonInstance {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LogCommonInstance[] $VALUES;
    public static final LogCommonInstance LIVE_AD_LOG;

    public static EnumEntries<LogCommonInstance> getEntries() {
        return $ENTRIES;
    }

    public static LogCommonInstance[] values() {
        return (LogCommonInstance[]) $VALUES.clone();
    }

    static {
        LogCommonInstance logCommonInstance = new LogCommonInstance();
        LIVE_AD_LOG = logCommonInstance;
        LogCommonInstance[] logCommonInstanceArr = {logCommonInstance};
        $VALUES = logCommonInstanceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(logCommonInstanceArr);
    }

    public static LogCommonInstance valueOf(String str) {
        return (LogCommonInstance) Enum.valueOf(LogCommonInstance.class, str);
    }
}
