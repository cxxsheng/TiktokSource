package com.ss.android.ugc.aweme.compliance.api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class TimingCloseType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TimingCloseType[] $VALUES;
    public static final TimingCloseType CUSTOM_TIME;
    public static final TimingCloseType NOT_OPEN;
    public static final TimingCloseType PLAY_OVER;
    public static final TimingCloseType STABLE_TIME;

    public static EnumEntries<TimingCloseType> getEntries() {
        return $ENTRIES;
    }

    public static TimingCloseType[] values() {
        return (TimingCloseType[]) $VALUES.clone();
    }

    static {
        TimingCloseType timingCloseType = new TimingCloseType("NOT_OPEN", 0);
        NOT_OPEN = timingCloseType;
        TimingCloseType timingCloseType2 = new TimingCloseType("PLAY_OVER", 1);
        PLAY_OVER = timingCloseType2;
        TimingCloseType timingCloseType3 = new TimingCloseType("STABLE_TIME", 2);
        STABLE_TIME = timingCloseType3;
        TimingCloseType timingCloseType4 = new TimingCloseType("CUSTOM_TIME", 3);
        CUSTOM_TIME = timingCloseType4;
        TimingCloseType[] timingCloseTypeArr = {timingCloseType, timingCloseType2, timingCloseType3, timingCloseType4};
        $VALUES = timingCloseTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(timingCloseTypeArr);
    }

    public static TimingCloseType valueOf(String str) {
        return (TimingCloseType) Enum.valueOf(TimingCloseType.class, str);
    }

    public TimingCloseType(String str, int i) {
    }
}
