package com.bytedance.android.livesdk.revenue.perf.wto;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class WTOPriorityType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ WTOPriorityType[] $VALUES;
    public static final WTOPriorityType BACKGROUND;
    public static final WTOPriorityType NOW;
    public static final WTOPriorityType PARSE;
    public static final WTOPriorityType SCHEDULE;
    public final String tag;

    public static EnumEntries<WTOPriorityType> getEntries() {
        return $ENTRIES;
    }

    public final String getTag() {
        return this.tag;
    }

    public static WTOPriorityType[] values() {
        return (WTOPriorityType[]) $VALUES.clone();
    }

    static {
        WTOPriorityType wTOPriorityType = new WTOPriorityType("NOW", 0, "NOW");
        NOW = wTOPriorityType;
        WTOPriorityType wTOPriorityType2 = new WTOPriorityType("SCHEDULE", 1, "SCHEDULE");
        SCHEDULE = wTOPriorityType2;
        WTOPriorityType wTOPriorityType3 = new WTOPriorityType("PARSE", 2, "PARSE");
        PARSE = wTOPriorityType3;
        WTOPriorityType wTOPriorityType4 = new WTOPriorityType("BACKGROUND", 3, "BACKGROUND");
        BACKGROUND = wTOPriorityType4;
        WTOPriorityType[] wTOPriorityTypeArr = {wTOPriorityType, wTOPriorityType2, wTOPriorityType3, wTOPriorityType4};
        $VALUES = wTOPriorityTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(wTOPriorityTypeArr);
    }

    public static WTOPriorityType valueOf(String str) {
        return (WTOPriorityType) Enum.valueOf(WTOPriorityType.class, str);
    }

    public WTOPriorityType(String str, int i, String str2) {
        this.tag = str2;
    }
}
