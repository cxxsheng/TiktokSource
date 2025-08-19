package com.ss.android.ugc.aweme.shortvideo.record;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes9.dex */
public final class TimeScope {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TimeScope[] $VALUES;
    public static final TimeScope TIME_15S;
    public static final TimeScope TIME_180S;
    public static final TimeScope TIME_60S;
    public final int duration;
    public final String tag;

    public static EnumEntries<TimeScope> getEntries() {
        return $ENTRIES;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final String getTag() {
        return this.tag;
    }

    public static TimeScope[] values() {
        return (TimeScope[]) $VALUES.clone();
    }

    static {
        TimeScope timeScope = new TimeScope("TIME_15S", 0, 15, "拍15s");
        TIME_15S = timeScope;
        TimeScope timeScope2 = new TimeScope("TIME_60S", 1, 60, "拍60s");
        TIME_60S = timeScope2;
        TimeScope timeScope3 = new TimeScope("TIME_180S", 2, 180, "拍180s");
        TIME_180S = timeScope3;
        TimeScope[] timeScopeArr = {timeScope, timeScope2, timeScope3};
        $VALUES = timeScopeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(timeScopeArr);
    }

    public static TimeScope valueOf(String str) {
        return (TimeScope) Enum.valueOf(TimeScope.class, str);
    }

    public TimeScope(String str, int i, int i2, String str2) {
        this.duration = i2;
        this.tag = str2;
    }
}
